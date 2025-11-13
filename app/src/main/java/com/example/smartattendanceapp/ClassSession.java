package com.example.smartattendanceapp;

import com.google.gson.annotations.SerializedName;
import java.util.UUID;

// This class represents a single Class Session from the server
public class ClassSession {

    // @SerializedName links the Java variable to the JSON key
    @SerializedName("unique_id")
    private UUID uniqueId;

    @SerializedName("course")
    private String courseName;

    @SerializedName("start_time")
    private String startTime;

    @SerializedName("end_time")
    private String endTime;

    // --- Getters ---
    public UUID getUniqueId() {
        return uniqueId;
    }

    public String getCourseName() {
        return courseName;
    }

    // This makes it display nicely in the list
    @Override
    public String toString() {
        // e.g., "Software Engineering (ends at 18:00)"
        // We'll just show the course name for simplicity
        return courseName;
    }
}