package com.company.embed.EmailService.Transient;

import java.time.Duration;

public class RetryCondition {
    private Duration delayBeforeRetry;
    private boolean retryAllowed;

    public RetryCondition(boolean retryAllowed, Duration delayBeforeRetry) {
        this.retryAllowed = retryAllowed;
        this.delayBeforeRetry = delayBeforeRetry;
    }

    public Duration getDelayBeforeRetry() {
        return delayBeforeRetry;
    }

    public void setDelayBeforeRetry(Duration delayBeforeRetry) {
        this.delayBeforeRetry = delayBeforeRetry;
    }

    public boolean isRetryAllowed() {
        return retryAllowed;
    }

    public void setRetryAllowed(boolean retryAllowed) {
        this.retryAllowed = retryAllowed;
    }
}
