package com.company.embed.EmailService.Model;

public final class ValidationRules {

    public static final String CANNOT_BE_NULL = "Value cannot be null.";
    public static final String INCLUSIVE_MAXIMUM = "Value exceeds inclusive maximum.";
    public static final String EXCLUSIVE_MAXIMUM = "Value exceeds exclusive maximum.";
    public static final String MAX_LENGTH = "String length exceeds maximum.";
    public static final String MIN_LENGTH = "String length is below minimum.";
    public static final String PATTERN = "Value does not match the required pattern.";
    public static final String MAX_ITEMS = "Collection size exceeds maximum items.";
    public static final String MIN_ITEMS = "Collection size is below minimum items.";
    public static final String UNIQUE_ITEMS = "Collection must contain unique items.";
    public static final String ENUM = "Value is not a valid enum constant.";
    public static final String MULTIPLE_OF = "Value must be a multiple of a given number.";
    public static final String INCLUSIVE_MINIMUM = "Value is less than inclusive minimum.";
    public static final String EXCLUSIVE_MINIMUM = "Value is less than exclusive minimum.";

    // Private constructor to prevent instantiation
    private ValidationRules() {
    }
}
