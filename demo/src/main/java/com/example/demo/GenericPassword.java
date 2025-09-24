package com.example.demo;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

public class GenericPassword {
    private final static PasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    public static void main(String[] args){
        System.out.println(generatePassword("admin"));
        System.out.println(generatePassword("user1"));
        System.out.println(generatePassword("user2"));
    }

    public static String generatePassword(String password){
        return passwordEncoder.encode(password);
    }
}
