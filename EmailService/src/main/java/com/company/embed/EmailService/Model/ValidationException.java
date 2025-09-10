package com.company.embed.EmailService.Model;

import java.io.Serial;

public class ValidationException extends RuntimeException {
    @Serial
    private static final long serialVersionUID = 1L;

    private final String rule;
    private final String target;
    private final Object details;

    public String getRule() {
        return rule;
    }

    public String getTarget() {
        return target;
    }

    public Object getDetails() {
        return details;
    }

    // Default constructor
    public ValidationException() {
        super();
        this.rule = null;
        this.target = null;
        this.details = null;
    }

    // Constructor with message
    public ValidationException(String message) {
        super(message, null);
        this.rule = null;
        this.target = null;
        this.details = null;
    }

    // Constructor with rule and target
    public ValidationException(String rule, String target) {
        super(String.format("'%s' %s.", target, rule), null);
        this.rule = rule;
        this.target = target;
        this.details = null;
    }

    // Constructor with rule, target, and details
    public ValidationException(String rule, String target, Object details) {
        super(String.format("'%s' %s '%s'.", target, rule, details), null);
        this.rule = rule;
        this.target = target;
        this.details = details;
    }

    // Constructor with message and inner exception
    public ValidationException(String message, Throwable cause) {
        super(message, cause);
        this.rule = null;
        this.target = null;
        this.details = null;
    }
}
