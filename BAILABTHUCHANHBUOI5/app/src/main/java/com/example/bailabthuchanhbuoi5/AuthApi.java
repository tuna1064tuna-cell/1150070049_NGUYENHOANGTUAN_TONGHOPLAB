package com.example.bailabthuchanhbuoi5;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.POST;

public interface AuthApi {

    @POST("api/auth/register")
    Call<ApiModels.ApiResponse> register(@Body ApiModels.AuthRequest req);

    @POST("api/auth/login")
    Call<ApiModels.ApiResponse> login(@Body ApiModels.AuthRequest req);
}
