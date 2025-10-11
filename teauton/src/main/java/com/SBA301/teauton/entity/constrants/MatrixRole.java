package com.SBA301.teauton.entity.constrants;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import lombok.Getter;

@Getter
public enum MatrixRole {
    CREATOR("Creator"),
    REVIEWER("Reviewer"),
    MODERATOR("Moderator"),
    OBSERVER("Observer");

    private final String label;

    MatrixRole(String label) {
        this.label = label;
    }

    @JsonValue
    @Override
    public String toString() {
        return label;
    }

    @JsonCreator
    public static MatrixRole fromValue(String input) {
        for (MatrixRole role : MatrixRole.values()) {
            if (role.label.equalsIgnoreCase(input) || role.name().equalsIgnoreCase(input)) {
                return role;
            }
        }
        throw new IllegalArgumentException("No matching role for: " + input);
    }
}
