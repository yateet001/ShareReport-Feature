package com.visa.Embed.Common;

import com.microsoft.applicationinsights.TelemetryClient;
import com.microsoft.applicationinsights.telemetry.TraceTelemetry;
import com.visa.Embed.Interface.ICustomTelemetry;

import org.springframework.stereotype.Service;

@Service
public class CustomTelemetry implements ICustomTelemetry {

    private final TelemetryClient telemetryClient;

    public CustomTelemetry(TelemetryClient telemetryClient) {
        this.telemetryClient = telemetryClient;
    }

    /**
     * Tracks and logs information about an event, including its context and associated user.
     *
     * @param eventName   Name of the event being tracked
     * @param message     Details or context about the event
     * @param traceId     Unique identifier for the trace (nullable)
     * @param parentId    Unique identifier of the parent trace
     * @param requestBody Request body associated with the trace (nullable)
     * @param authUserId  Authenticated user associated with the trace
     */
    @Override
    public void trackTrace(String eventName, String message, String traceId, String parentId, String requestBody, String authUserId) {
        TraceTelemetry traceTelemetry = new TraceTelemetry(message);
        traceTelemetry.getContext().getOperation().setName(eventName);
        traceTelemetry.getContext().getOperation().setParentId(parentId);
        if (traceId != null && !traceId.isEmpty()) {
            traceTelemetry.getContext().getOperation().setId(traceId);
        }
        if (requestBody != null && !requestBody.isEmpty()) {
            traceTelemetry.getProperties().put("requestBody", requestBody);
        }
        if (authUserId != null && !authUserId.isEmpty()) {
            traceTelemetry.getProperties().put("Authorized User Id", authUserId);
        }
        telemetryClient.trackTrace(traceTelemetry);
    }
    
    @Override
    public void trackTrace(String eventName, String message) {
        trackTrace(eventName, message, null, null, null, null);
    }

    @Override
    public void trackTrace(String message) {
        trackTrace(null, message, null, null, null, null);
    }

}