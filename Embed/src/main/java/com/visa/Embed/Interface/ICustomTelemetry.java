package com.visa.Embed.Interface;

public interface ICustomTelemetry {

    /**
     * Tracks a trace event with full details.
     *
     * @param eventName   Name of the event
     * @param message     Message for the trace
     * @param traceId     Optional trace ID
     * @param parentId    Optional parent ID
     * @param requestBody Optional request body
     * @param authUserId  Optional authenticated user ID
     */
    void trackTrace(String eventName, String message, String traceId, String parentId, String requestBody, String authUserId);

    /**
     * Tracks a trace event with event name and message.
     *
     * @param eventName Name of the event
     * @param message   Message for the trace
     */
    void trackTrace(String eventName, String message);

    /**
     * Tracks a trace event with just a message.
     *
     * @param message Message for the trace
     */
    void trackTrace(String message);
}
