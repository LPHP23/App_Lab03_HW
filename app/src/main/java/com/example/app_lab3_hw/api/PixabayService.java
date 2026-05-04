package com.example.app_lab3_hw.api;

import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Query;

public interface PixabayService {

    @GET("api/")
    Call<PixabayResponse> getImages(
            @Query("key") String apiKey,
            @Query("q") String query,
            @Query("page") int page,
            @Query("per_page") int perPage
    );
}