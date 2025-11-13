package com.example.smartattendanceapp;

// This class represents the JSON we SEND to the server
public class LoginRequest {
    private String username;
    private String password;

    public LoginRequest(String username, String password) {
        this.username = username;
        this.password = password;
    }
}