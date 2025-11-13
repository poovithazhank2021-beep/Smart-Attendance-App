package com.example.smartattendanceapp;

// This class represents the JSON response we get
// back after trying to mark attendance.
// e.g., {"status": "success", "message": "Attendance marked!"}
public class AttendanceResponse {

    private String status;
    private String message;

    // Getters
    public String getStatus() {
        return status;
    }

    public String getMessage() {
        return message;
    }
}