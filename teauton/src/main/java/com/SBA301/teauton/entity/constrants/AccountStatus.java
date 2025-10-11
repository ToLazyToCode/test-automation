package com.SBA301.teauton.entity.constrants;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import lombok.Getter;

@Getter
public enum AccountStatus {
    ACTIVE("Active"),
    INACTIVE("Inactive"),
    SUSPENDED("Suspended"),
    LOCKED("Locked");

    private final String label;

    AccountStatus(String label) {
        this.label = label;
    }

    @JsonValue
    @Override
    public String toString() {
        return label;
    }

    @JsonCreator
    public static AccountStatus fromValue(String input) {
        for (AccountStatus status : AccountStatus.values()) {
            if (status.label.equalsIgnoreCase(input) || status.name().equalsIgnoreCase(input)) {
                return status;
            }
        }
        throw new IllegalArgumentException("No matching role for: " + input);
    }
}

