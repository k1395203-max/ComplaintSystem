package com.project.model;

public class Complaint {

    private int id;
    private String title;
    private String status;

    // Constructor
    public Complaint(int id, String title, String status) {
        this.id = id;
        this.title = title;
        this.status = status;
    }

    // Getters
    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getStatus() {
        return status;
    }
}