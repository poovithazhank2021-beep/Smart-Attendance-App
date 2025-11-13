package com.example.smartattendanceapp;

// IMPORT THESE NEW CLASSES
import android.content.Intent;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import java.util.List;
import java.util.UUID;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class AttendanceActivity extends AppCompatActivity {

    private String authToken;
    private ApiService apiService;

    private ListView listViewClasses;
    private TextView textViewStatus;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_attendance);

        // Find the views from our XML
        listViewClasses = findViewById(R.id.listViewClasses);
        textViewStatus = findViewById(R.id.textViewStatus);

        // 1. Get the token that MainActivity sent us
        authToken = getIntent().getStringExtra("AUTH_TOKEN");
        if (authToken == null || authToken.isEmpty()) {
            Toast.makeText(this, "Fatal Error: No auth token", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        // Add "Token " prefix, as required by Django REST Framework
        authToken = "Token " + authToken;

        // 2. Get the API service
        apiService = ApiClient.getClient().create(ApiService.class);

        // 3. Fetch the classes
        fetchActiveClasses();

        // --- 4. (THIS IS THE NEW CODE) Find and set up the history button ---
        Button historyButton = findViewById(R.id.buttonViewHistory);
        historyButton.setOnClickListener(v -> {
            // Create an intent to open the HistoryActivity
            Intent intent = new Intent(AttendanceActivity.this, HistoryActivity.class);

            // Pass the auth token to the history screen
            intent.putExtra("AUTH_TOKEN", authToken); // 'authToken' is your existing token variable

            // Start the new activity
            startActivity(intent);
        });
    }

    private void fetchActiveClasses() {
        // (This function stays exactly the same)
        textViewStatus.setText("Loading classes...");
        textViewStatus.setVisibility(View.VISIBLE);

        Call<List<ClassSession>> call = apiService.getActiveSessions(authToken);
        call.enqueue(new Callback<List<ClassSession>>() {
            @Override
            public void onResponse(Call<List<ClassSession>> call, Response<List<ClassSession>> response) {
                if (response.isSuccessful() && response.body() != null) {
                    List<ClassSession> classes = response.body();

                    if (classes.isEmpty()) {
                        textViewStatus.setText("No active classes right now.");
                    } else {
                        textViewStatus.setVisibility(View.GONE);
                        populateListView(classes);
                    }
                } else {
                    textViewStatus.setText("Error fetching classes.");
                    Log.e("ATTENDANCE_ERROR", "Code: " + response.code());
                }
            }

            @Override
            public void onFailure(Call<List<ClassSession>> call, Throwable t) {
                textViewStatus.setText("Network Error. Could not connect.");
                Log.e("ATTENDANCE_FAILURE", t.getMessage());
            }
        });
    }

    private void populateListView(List<ClassSession> classes) {
        // (This function stays exactly the same)
        ArrayAdapter<ClassSession> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_list_item_1,
                classes
        );
        listViewClasses.setAdapter(adapter);

        listViewClasses.setOnItemClickListener((parent, view, position, id) -> {
            ClassSession selectedClass = classes.get(position);
            UUID sessionUUID = selectedClass.getUniqueId();
            markAttendance(sessionUUID);
        });
    }

    private void markAttendance(UUID sessionUUID) {
        // (This function stays exactly the same)
        if (authToken == null || sessionUUID == null) return;

        Toast.makeText(this, "Submitting attendance...", Toast.LENGTH_SHORT).show();

        Call<AttendanceResponse> call = apiService.markAttendance(authToken, sessionUUID);
        call.enqueue(new Callback<AttendanceResponse>() {
            @Override
            public void onResponse(Call<AttendanceResponse> call, Response<AttendanceResponse> response) {
                if (response.isSuccessful() && response.body() != null) {
                    String serverMessage = response.body().getMessage();
                    Toast.makeText(AttendanceActivity.this, serverMessage, Toast.LENGTH_LONG).show();

                } else {
                    String errorMessage = "Failed to mark attendance.";
                    try {
                        if (response.errorBody() != null) {
                            errorMessage = "Error: " + response.code();
                            Log.e("MARK_ATTENDANCE", response.errorBody().string());
                        }
                    } catch (Exception e) {
                        Log.e("MARK_ATTANT_PARSE", "Error parsing error body", e);
                    }
                    Toast.makeText(AttendanceActivity.this, errorMessage, Toast.LENGTH_LONG).show();
                }
                fetchActiveClasses();
            }

            @Override
            public void onFailure(Call<AttendanceResponse> call, Throwable t) {
                Toast.makeText(AttendanceActivity.this, "Network Error: " + t.getMessage(), Toast.LENGTH_LONG).show();
            }
        });
    }

}