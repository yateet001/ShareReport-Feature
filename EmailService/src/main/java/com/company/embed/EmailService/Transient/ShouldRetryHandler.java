package com.company.embed.EmailService.Transient;

@FunctionalInterface
public interface ShouldRetryHandler {
    RetryCondition shouldRetry(int retryCount, Exception lastException);
}
