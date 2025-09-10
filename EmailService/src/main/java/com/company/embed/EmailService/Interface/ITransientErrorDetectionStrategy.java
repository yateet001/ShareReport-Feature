package com.company.embed.EmailService.Interface;

public interface ITransientErrorDetectionStrategy {
    boolean isTransient(Exception ex);
}
