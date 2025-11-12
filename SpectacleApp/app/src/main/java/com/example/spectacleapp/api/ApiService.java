package com.example.spectacleapp.api;

import com.example.spectacleapp.models.Spectacle;
import com.example.spectacleapp.models.ReservationRequest;

import java.util.List;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Path;
import retrofit2.http.Query;

public interface ApiService {

    @GET("upcoming")
    Call<List<Spectacle>> getUpcomingSpectacles();

    @GET("search")
    Call<List<Spectacle>> searchSpectacles(
            @Query("startDate") String startDate,
            @Query("endDate") String endDate,
            @Query("type") String type
    );

    @GET("{id}/availability")
    Call<Integer> getAvailablePlaces(@Path("id") int id);

    @POST("reservations")
    Call<Void> reserverPlaces(@Body ReservationRequest request);
}
