package com.visa.Embed.Common;

import com.fasterxml.jackson.databind.ObjectMapper;
import java.util.HashMap;
import java.util.Map;

public class JsonResponseHandler {

    private static final ObjectMapper mapper = new ObjectMapper();

    /**
     * Convert an exception to a JSON string with error details.
     */
    public static String jsonError(Exception ex) {
        try {
            Map<String, Object> errorMap = new HashMap<>();
            errorMap.put("message", ex.getMessage());
            errorMap.put("type", ex.getClass().getSimpleName());
            return mapper.writeValueAsString(errorMap);
        } catch (Exception e) {
            return "{\"message\":\"Error converting exception to JSON\"}";
        }
    }
    
 // ✅ Generic success response
    public static Map<String, Object> successResponse(String message) {
        Map<String, Object> response = new HashMap<>();
        response.put("status", "success");
        response.put("message", message);
        return response;
    }

    // ✅ Generic created response
    public static Map<String, Object> createdResponse(String message) {
        Map<String, Object> response = new HashMap<>();
        response.put("status", "created");
        response.put("message", message);
        return response;
    }

    // ✅ Generic error response
    public static Map<String, Object> errorResponse(String message) {
        Map<String, Object> response = new HashMap<>();
        response.put("status", "error");
        response.put("message", message);
        return response;
    }
}
