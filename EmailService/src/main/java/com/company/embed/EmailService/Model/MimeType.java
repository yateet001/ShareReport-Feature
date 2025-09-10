package com.company.embed.EmailService.Model;

/**
 * Class for MIME types.
 */
public final class MimeType {

    private MimeType() {
        // private constructor to prevent instantiation
    }

    public static final String PDF = "application/pdf";
    public static final String PPTX = "application/vnd.openxmlformats-officedocument.presentationml.presentation";
    public static final String XLSX = "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet";
    public static final String CSV = "text/csv";
    public static final String PNG = "image/png";
    public static final String DOCX = "application/vnd.openxmlformats-officedocument.wordprocessingml.document";
}
