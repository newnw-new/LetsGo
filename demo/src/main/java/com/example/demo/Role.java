package com.example.demo;

import lombok.Getter;

@Getter
public enum Role {
    ADMIN("ADMIN"), USER("USER");

    private final String roleString;
    Role(String roleString) {
        this.roleString = roleString;
    }
}
