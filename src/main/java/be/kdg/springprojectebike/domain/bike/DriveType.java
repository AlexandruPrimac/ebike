package be.kdg.springprojectebike.domain.bike;

import lombok.Getter;

@Getter
public enum DriveType {
    CHAIN("Chain"),
    BELT("Belt");

    private final String name;

    DriveType(String name) {
        this.name = name;
    }

}
