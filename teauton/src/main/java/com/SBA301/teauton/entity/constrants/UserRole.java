package com.SBA301.teauton.entity.constrants;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import lombok.Getter;

@Getter
public enum UserRole {
    TEACHER("Teacher"),
    ADMIN("Administrator"),
    STUDENT("Student");

    private final String value;

    UserRole(String value) {
        this.value = value;
    }

    @JsonValue
    @Override
    public String toString() {
        return value;
    }

    @JsonCreator
    public static UserRole fromValue(String input) {
        for (UserRole role : UserRole.values()) {
            if (role.value.equalsIgnoreCase(input) || role.name().equalsIgnoreCase(input)) {
                return role;
            }
        }
        throw new IllegalArgumentException("No matching role for: " + input);
    }
}


