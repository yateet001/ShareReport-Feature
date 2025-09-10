package com.company.embed.EmailService.Transient;

import com.company.embed.EmailService.Interface.ITransientErrorDetectionStrategy;

public class TransientErrorIgnoreStrategy implements ITransientErrorDetectionStrategy {

    @Override
    public boolean isTransient(Exception ex) {
        return false;
    }
}
