import type { IModalStyles, IDropdownStyles, IButtonStyles, ICheckboxStyles } from "@fluentui/react";

// Modal container styles (partial to avoid type errors)
export const exportModalStyles: Partial<IModalStyles> = {
    main: {
        maxWidth: 400,
        borderRadius: 10,
        padding: 24,
        boxShadow: "0 8px 20px rgba(0,0,0,0.3)",
    },
};

// Dropdown styles
export const exportDropdownStyles: Partial<IDropdownStyles> = {
    dropdown: {
        width: "100%",
    },
};

// Button styles
export const exportButtonStyles: Partial<IButtonStyles> = {
    root: {
        borderRadius: 6,
        padding: "8px 16px",
        fontWeight: 500,
    },
};

// Checkbox styles
export const exportCheckboxStyles: Partial<ICheckboxStyles> = {
    root: {
        marginTop: 8,
    },
};

// Form container styles
export const exportFormContainer: React.CSSProperties = {
    display: "flex",
    flexDirection: "column",
    gap: 15,
};
