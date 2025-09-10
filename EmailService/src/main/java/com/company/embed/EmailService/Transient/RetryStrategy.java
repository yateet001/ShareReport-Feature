package com.company.embed.EmailService.Transient;

import java.time.Duration;

public abstract class RetryStrategy {

    public static final int DEFAULT_CLIENT_RETRY_COUNT = 10;
    public static final Duration DEFAULT_RETRY_INTERVAL = Duration.ofSeconds(1);
    public static final boolean DEFAULT_FIRST_FAST_RETRY = true;

    private final String name;
    private boolean fastFirstRetry;

    protected RetryStrategy(String name, boolean firstFastRetry) {
        this.name = name;
        this.fastFirstRetry = firstFastRetry;
    }

    public boolean isFastFirstRetry() {
        return fastFirstRetry;
    }

    public void setFastFirstRetry(boolean fastFirstRetry) {
        this.fastFirstRetry = fastFirstRetry;
    }

    public String getName() {
        return name;
    }

    public abstract ShouldRetryHandler getShouldRetryHandler();
}
