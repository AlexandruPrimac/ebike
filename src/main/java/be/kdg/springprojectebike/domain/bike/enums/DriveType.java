package be.kdg.springprojectebike.domain.bike.enums;

import lombok.Getter;

@Getter
public enum DriveType {
    CHAIN("Chain"),
    BELT("Belt");

    private final String displayName;

    DriveType(String name) {
        this.displayName = name;
    }

}
