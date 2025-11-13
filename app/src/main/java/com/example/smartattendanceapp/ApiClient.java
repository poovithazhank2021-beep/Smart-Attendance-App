package com.example.smartattendanceapp;

import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class ApiClient {

    // --- THIS IS THE IMPORTANT PART ---
    // Your Python server is at "http://127.0.0.1:8000/"
    // The Android Emulator cannot use 127.0.0.1.
    // You MUST use this special IP address: "http://10.0.2.2:8000/"
    // --- THIS IS YOUR NEW, FINAL CODE ---
    public static final String BASE_URL = "https://Poovithazhan.pythonanywhere.com/";
    // ----------------------------------

    private static Retrofit retrofit = null;

    public static Retrofit getClient() {
        if (retrofit == null) {
            retrofit = new Retrofit.Builder()
                    .baseUrl(BASE_URL)
                    .addConverterFactory(GsonConverterFactory.create())
                    .build();
        }
        return retrofit;
    }
}