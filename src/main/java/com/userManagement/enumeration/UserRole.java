package com.userManagement.enumeration;

import lombok.Getter;

@Getter
public enum UserRole {

    ADMIN("Admin"),
    USER("User");

    private final String label;

    UserRole(String label) {
        this.label = label;
    }

    public static UserRole getDefault(){
        return USER;
    }
}
