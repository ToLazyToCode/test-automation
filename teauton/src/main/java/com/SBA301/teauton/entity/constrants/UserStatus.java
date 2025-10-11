package com.SBA301.teauton.entity.constrants;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import lombok.Getter;

@Getter
public enum UserStatus {
    ACTIVE("Active"),
    INACTIVE("Inactive"),
    SUSPENDED("Suspended");

    private final String value;

    UserStatus(String value) {
        this.value = value;
    }

    @JsonValue
    @Override
    public String toString() {
        return value;
    }

    @JsonCreator
    public static UserStatus fromValue(String input) {
        for (UserStatus status : UserStatus.values()) {
            if (status.value.equalsIgnoreCase(input) || status.name().equalsIgnoreCase(input)) {
                return status;
            }
        }
        return null;
    }
}
