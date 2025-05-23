package be.kdg.springprojectebike.domain.test.enums;

import lombok.Getter;

@Getter
public enum FunctionStatus {
    YES("Yes"),
    NO("No"),
    NOT_APPLICABLE("N/A"),
    NOT_CHECKED("Not Checked");

    private final String displayName;

    FunctionStatus(String displayName) {
        this.displayName = displayName;
    }
}

