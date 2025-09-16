package com.example.audiobooklibraryapp.api;

import com.example.audiobooklibraryapp.api.dtos.AudiobookDetailsDto;
import com.example.audiobooklibraryapp.api.dtos.AudiobookDto;
import com.example.audiobooklibraryapp.api.dtos.CreateMarkerRequest;
import com.example.audiobooklibraryapp.api.dtos.PagedResult;
import com.example.audiobooklibraryapp.api.dtos.PlaybackProgressDto;
import com.example.audiobooklibraryapp.api.dtos.TimelineMarkerDto;
import com.example.audiobooklibraryapp.api.dtos.UpdateProgressRequest;

import java.util.List;
import retrofit2.Call;
import retrofit2.http.*;

public interface ApiService {

    @GET("api/books")
    Call<PagedResult<AudiobookDto>> getBooks(@Query("skip") int skip, @Query("take") int take);

    @GET("api/books/{id}")
    Call<AudiobookDetailsDto> getBook(@Path("id") String id);

    @GET("api/progress/{bookId}")
    Call<PlaybackProgressDto> getProgress(@Path("bookId") String bookId);

    @PUT("api/progress")
    Call<PlaybackProgressDto> upsertProgress(@Body UpdateProgressRequest body);

    @GET("api/markers/book/{bookId}")
    Call<PagedResult<TimelineMarkerDto>> getMarkers(
            @Path("bookId") String bookId,
            @Query("partId") String partIdNullable,
            @Query("skip") int skip,
            @Query("take") int take
    );

    @POST("api/markers")
    Call<TimelineMarkerDto> createMarker(@Body CreateMarkerRequest body);

    @POST("api/markers/{markerId}/like")
    Call<Void> likeMarker(@Path("markerId") String markerId);
}
