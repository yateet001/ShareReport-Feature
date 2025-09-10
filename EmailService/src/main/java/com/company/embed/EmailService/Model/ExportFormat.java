package com.company.embed.EmailService.Model;

/**
 * Class for export format constants.
 */
public final class ExportFormat {

    public static final String PDF = "pdf";
    public static final String PPTX = "pptx";
    public static final String XLSX = "xlsx";
    public static final String CSV = "csv";
    public static final String PNG = "png";
    public static final String DOCX = "docx";

    // Private constructor to prevent instantiation
    private ExportFormat() {
        throw new UnsupportedOperationException("This is a constants class and cannot be instantiated");
    }
}
