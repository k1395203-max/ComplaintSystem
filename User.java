package com.project.model;

public class User {

    private int userId;
    private String username;

    // Constructor
    public User(int userId, String username) {
        this.userId = userId;
        this.username = username;
    }

    // Getters
    public int getUserId() {
        return userId;
    }

    public String getUsername() {
        return username;
    }
}