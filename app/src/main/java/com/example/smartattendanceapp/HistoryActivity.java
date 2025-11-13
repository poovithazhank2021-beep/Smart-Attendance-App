package com.example.smartattendanceapp;

import androidx.appcompat.app.AppCompatActivity;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;
import java.util.List;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class HistoryActivity extends AppCompatActivity {

    private String authToken;
    private ApiService apiService;
    private ListView listViewHistory;
    private TextView textViewStatus;
    private HistoryAdapter adapter;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_history);

        listViewHistory = findViewById(R.id.listViewHistory);
        textViewStatus = findViewById(R.id.textViewStatus);

        // 1. Get the token
        authToken = getIntent().getStringExtra("AUTH_TOKEN");
        if (authToken == null || authToken.isEmpty()) {
            Toast.makeText(this, "Fatal Error: No auth token", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        // 2. Get API service
        apiService = ApiClient.getClient().create(ApiService.class);

        // 3. Fetch the history
        fetchHistory();
    }

    private void fetchHistory() {
        textViewStatus.setText("Loading history...");
        textViewStatus.setVisibility(View.VISIBLE);

        // 4. Make the API call
        Call<List<AttendanceHistoryRecord>> call = apiService.getMyHistory(authToken);
        call.enqueue(new Callback<List<AttendanceHistoryRecord>>() {
            @Override
            public void onResponse(Call<List<AttendanceHistoryRecord>> call, Response<List<AttendanceHistoryRecord>> response) {
                if (response.isSuccessful() && response.body() != null) {
                    List<AttendanceHistoryRecord> historyList = response.body();

                    if (historyList.isEmpty()) {
                        textViewStatus.setText("No attendance history found.");
                    } else {
                        // Success! Hide status and show list
                        textViewStatus.setVisibility(View.GONE);

                        // 5. Use our new custom adapter
                        adapter = new HistoryAdapter(HistoryActivity.this, historyList);
                        listViewHistory.setAdapter(adapter);
                    }
                } else {
                    textViewStatus.setText("Error fetching history.");
                    Log.e("HISTORY_ERROR", "Code: " + response.code());
                }
            }

            @Override
            public void onFailure(Call<List<AttendanceHistoryRecord>> call, Throwable t) {
                textViewStatus.setText("Network Error. Could not connect.");
                Log.e("HISTORY_FAILURE", t.getMessage());
            }
        });
    }
}