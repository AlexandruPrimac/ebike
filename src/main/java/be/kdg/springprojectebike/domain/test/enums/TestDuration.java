package be.kdg.springprojectebike.domain.test.enums;

import lombok.Getter;

@Getter
public enum TestDuration {
    SHORT("Short"),
    MEDIUM("Medium"),
    LONG("Long");

    private final String displayName;

    TestDuration(String name) {
        this.displayName = name;
    }
}
