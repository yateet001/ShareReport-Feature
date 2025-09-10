package com.company.embed.EmailService.Model;

import java.io.ByteArrayOutputStream;

/**
 * Class for visual export result.
 */
public class VisualExportResult {

    private String uri;
    private String message;
    private ByteArrayOutputStream stream;

    public String getUri() { return uri; }
    public void setUri(String uri) { this.uri = uri; }

    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }

    public ByteArrayOutputStream getStream() { return stream; }
    public void setStream(ByteArrayOutputStream stream) { this.stream = stream; }
}