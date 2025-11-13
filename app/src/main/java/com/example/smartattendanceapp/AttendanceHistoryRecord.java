package com.example.smartattendanceapp;

import com.google.gson.annotations.SerializedName;

// This class represents a single row of attendance history
public class AttendanceHistoryRecord {

    @SerializedName("session_course")
    private String courseName;

    @SerializedName("session_start")
    private String startTime; // We get this as a string

    @SerializedName("status")
    private boolean status; // true = Present, false = Absent

    // Getters
    public String getCourseName() {
        return courseName;
    }

    public String getStartTime() {
        // We can format this later to be prettier
        return startTime;
    }

    public boolean getStatus() {
        return status;
    }
}