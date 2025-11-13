package com.example.smartattendanceapp; // Make sure this matches your package name

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log; // Import Log for debugging
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.Toast;

// Imports for Networking
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class MainActivity extends AppCompatActivity {

    private EditText editTextUsername;
    private EditText editTextPassword;
    private Button buttonLogin;
    private ProgressBar progressBar;

    // This is our API service, defined in ApiService.java
    private ApiService apiService;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Find the UI elements
        editTextUsername = findViewById(R.id.editTextUsername);
        editTextPassword = findViewById(R.id.editTextPassword);
        buttonLogin = findViewById(R.id.buttonLogin);
        progressBar = findViewById(R.id.progressBar);

        // Get an instance of our API service from the ApiClient
        apiService = ApiClient.getClient().create(ApiService.class);

        // Set a click listener on the login button
        buttonLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                login(); // Call the login function
            }
        });
    }

    // This is the function that does the API call
    private void login() {
        String username = editTextUsername.getText().toString().trim();
        String password = editTextPassword.getText().toString().trim();

        if (username.isEmpty() || password.isEmpty()) {
            Toast.makeText(this, "Please enter username and password", Toast.LENGTH_SHORT).show();
            return;
        }

        // --- THIS IS THE NEW NETWORK CODE ---

        // 1. Show the progress bar and disable the button
        progressBar.setVisibility(View.VISIBLE);
        buttonLogin.setEnabled(false);

        // 2. Create the LoginRequest object
        LoginRequest loginRequest = new LoginRequest(username, password);

        // 3. Make the API call
        Call<LoginResponse> call = apiService.login(loginRequest);
        call.enqueue(new Callback<LoginResponse>() {
            @Override
            public void onResponse(Call<LoginResponse> call, Response<LoginResponse> response) {
                // Hide progress bar
                progressBar.setVisibility(View.GONE);
                buttonLogin.setEnabled(true);

                // 4. Check if the server response was successful (HTTP 200)
                if (response.isSuccessful() && response.body() != null) {
                    // Success! We got a token.
                    String token = response.body().getToken();
                    Toast.makeText(MainActivity.this, "Login Successful!", Toast.LENGTH_SHORT).show();

// Log the token so we can see it
                    Log.d("LOGIN_SUCCESS", "Token: " + token);

// --- START THE NEW ACTIVITY ---
// Create an "intent" to open the AttendanceActivity
                    Intent intent = new Intent(MainActivity.this, AttendanceActivity.class);

// Pass the token to the new activity so it can make API calls
                    intent.putExtra("AUTH_TOKEN", token);

// Start the new activity
                    startActivity(intent);

// Finish and close the login activity (so user can't press "back" to it)
                    finish();

                } else {
                    // Login failed (e.g., wrong password, HTTP 400)
                    Toast.makeText(MainActivity.this, "Login Failed: Wrong username or password", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<LoginResponse> call, Throwable t) {
                // This happens if there is a network error (e.g., server is off, no internet)
                progressBar.setVisibility(View.GONE);
                buttonLogin.setEnabled(true);

                Toast.makeText(MainActivity.this, "Network Error: " + t.getMessage(), Toast.LENGTH_SHORT).show();
                Log.e("LOGIN_FAILURE", t.getMessage());
            }
        });
    }
}