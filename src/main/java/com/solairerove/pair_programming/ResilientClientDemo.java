package com.solairerove.pair_programming;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;
import java.util.function.LongSupplier;

public final class ResilientClientDemo {

    public record Request(String serviceId, String body) {

    }

    public record Response(int status, String body) {
        boolean isFailed() {
            return status >= 500;
        }
    }

    public static final class BreakerConfig {
        final int failureThreshold;
        final long failureWindowMillis;
        final long coolDownMillis;
        final int maxAttempts;

        public BreakerConfig(int failureThreshold, long failureWindowMillis, long coolDownMillis, int maxAttempts) {
            if (failureThreshold <= 0 || maxAttempts <= 0) {
                throw new IllegalArgumentException("failureThreshold and maxAttempts must be positive");
            }

            this.failureThreshold = failureThreshold;
            this.failureWindowMillis = failureWindowMillis;
            this.coolDownMillis = coolDownMillis;
            this.maxAttempts = maxAttempts;
        }
    }

    public interface Downstream {
        Response execute(Request request);
    }

    public static final class CircuitBreaker {
        private final BreakerConfig config;
        private final LongSupplier clock;
        private final Deque<Long> failures = new ArrayDeque<>();
        private Long cooldownUntil;

        public CircuitBreaker(BreakerConfig config, LongSupplier clock) {
            this.config = config;
            this.clock = clock;
        }

        synchronized boolean allowRequest() {
            if (cooldownUntil == null) {
                return true;
            }

            long now = clock.getAsLong();
            if (now < cooldownUntil) {
                return false;
            }

            cooldownUntil = null;
            failures.clear();

            return true;
        }

        synchronized void recordFailure() {
            long now = clock.getAsLong();
            long cutoff = now - config.failureWindowMillis;
            while (!failures.isEmpty() && failures.peekFirst() < cutoff) {
                failures.pollFirst();
            }
            failures.addLast(now);

            if (failures.size() >= config.failureThreshold) {
                cooldownUntil = now + config.coolDownMillis;
                failures.clear();
            }
        }

        synchronized void recordSuccess() {
            /*
            no-op
             */
        }

        BreakerConfig config() {
            return config;
        }
    }

    public static final class ResilientHttpClient {
        private static final int FAIL_FAST_STATUS = 503;

        private final Downstream downstream;
        private final LongSupplier clock;
        private final Map<String, CircuitBreaker> breakers = new ConcurrentHashMap<>();
        private final Function<String, BreakerConfig> configs;

        public ResilientHttpClient(Downstream downstream, LongSupplier clock, Function<String, BreakerConfig> configs) {
            this.downstream = downstream;
            this.clock = clock;
            this.configs = configs;
        }

        public Response execute(Request request) {
            CircuitBreaker breaker = breakers.computeIfAbsent(
                    request.serviceId(),
                    id -> new CircuitBreaker(configs.apply(id), clock)
            );

            if (!breaker.allowRequest()) {
                return new Response(FAIL_FAST_STATUS, "Circuit open for " + request.serviceId());
            }

            Response last = null;
            BreakerConfig config = breaker.config();
            for (int attempt = 0; attempt < config.maxAttempts; attempt++) {
                try {
                    last = downstream.execute(request);
                } catch (RuntimeException e) {
                    last = new Response(500, "downstream error: " + e.getMessage());
                }

                if (!last.isFailed()) {
                    breaker.recordSuccess();
                    return last;
                }
            }
            breaker.recordFailure();

            return last;
        }
    }
}
