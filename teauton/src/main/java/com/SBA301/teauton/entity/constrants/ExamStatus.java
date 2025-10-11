package com.SBA301.teauton.entity.constrants;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import lombok.Getter;

@Getter
public enum ExamStatus {
    DRAFT("Draft"),
    PUBLISHED("Published"),
    ACTIVE("Active"),
    COMPLETED("Completed"),
    ARCHIVED("Archived");

    private final String value;

    ExamStatus(String value) {
        this.value = value;
    }

    @JsonValue
    @Override
    public String toString() {
        return value;
    }

    @JsonCreator
    public static ExamStatus fromValue(String input) {
        for (ExamStatus status : ExamStatus.values()) {
            if (status.value.equalsIgnoreCase(input) || status.name().equalsIgnoreCase(input)) {
                return status;
            }
        }
        throw new IllegalArgumentException("No matching role for: " + input);
    }
}
