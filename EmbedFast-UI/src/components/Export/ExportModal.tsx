import React from "react";
import {
    Dialog,
    DialogType,
    DialogFooter,
    PrimaryButton,
    DefaultButton,
    Checkbox,
    Dropdown,
    type IDropdownOption,
} from "@fluentui/react";

import {
    exportModalStyles,
    exportDropdownStyles,
    exportButtonStyles,
    exportCheckboxStyles,
    exportFormContainer,
} from "./ExportModal.style";

export interface ExportModalProps {
    isOpen: boolean;
    onClose: () => void;
}

// Dropdown options
const EXPORT_WITH_OPTIONS: IDropdownOption[] = [
    { key: "option1", text: "Option 1" },
    { key: "option2", text: "Option 2" },
];

const EXPORT_TYPE_OPTIONS: IDropdownOption[] = [
    { key: "pdf", text: "PDF" },
    { key: "excel", text: "Excel" },
];

const ExportModal: React.FC<ExportModalProps> = ({ isOpen, onClose }) => {
    const handleExport = () => {
        // Add your export logic here
        console.log("Export clicked");
    };

    return (
        <Dialog
            hidden={!isOpen}
            onDismiss={onClose}
            dialogContentProps={{
                type: DialogType.normal,
                title: "Export",
                closeButtonAriaLabel: "Close",
            }}
            modalProps={{
                isBlocking: true,
                styles: exportModalStyles,
            }}
        >
            <form style={exportFormContainer}>
                <div>
                    <label htmlFor="exportWith">Export With</label>
                    <Dropdown
                        id="exportWith"
                        placeholder="Select"
                        options={EXPORT_WITH_OPTIONS}
                        styles={exportDropdownStyles}
                    />
                </div>

                <div>
                    <label htmlFor="exportType">Export Type</label>
                    <Dropdown
                        id="exportType"
                        placeholder="Select"
                        options={EXPORT_TYPE_OPTIONS}
                        styles={exportDropdownStyles}
                    />
                </div>

                <Checkbox label="Only export current page" styles={exportCheckboxStyles} />
            </form>

            <DialogFooter>
                <DefaultButton text="Cancel" styles={exportButtonStyles} onClick={onClose} />
                <PrimaryButton text="Export" styles={exportButtonStyles} onClick={handleExport} />
            </DialogFooter>
        </Dialog>
    );
};

export default ExportModal;
