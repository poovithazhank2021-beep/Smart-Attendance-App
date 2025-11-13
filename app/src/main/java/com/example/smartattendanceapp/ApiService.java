package com.example.smartattendanceapp;

// Import all necessary classes
import java.util.List;
import java.util.UUID;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.GET;   // <-- This is the missing import
import retrofit2.http.Header;
import retrofit2.http.POST;
import retrofit2.http.Path;

public interface ApiService {

    @POST("api-token-auth/")
    Call<LoginResponse> login(@Body LoginRequest body);

    @GET("api/sessions/")
    Call<List<ClassSession>> getActiveSessions(@Header("Authorization") String authToken);

    @POST("api/mark/{session_id}/")
    Call<AttendanceResponse> markAttendance(
            @Header("Authorization") String authToken,
            @Path("session_id") UUID sessionId
    );

    // This is the new method
    @GET("api/my-history/")
    Call<List<AttendanceHistoryRecord>> getMyHistory(@Header("Authorization") String authToken);

}