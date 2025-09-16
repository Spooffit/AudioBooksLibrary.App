package com.example.audiobooklibraryapp.api;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import com.example.audiobooklibraryapp.api.dtos.AudiobookDetailsDto;
import com.example.audiobooklibraryapp.api.dtos.AudiobookDto;
import com.example.audiobooklibraryapp.api.dtos.CreateMarkerRequest;
import com.example.audiobooklibraryapp.api.dtos.PagedResult;
import com.example.audiobooklibraryapp.api.dtos.PlaybackProgressDto;
import com.example.audiobooklibraryapp.api.dtos.TimelineMarkerDto;
import com.example.audiobooklibraryapp.api.dtos.UpdateProgressRequest;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class Repository {
    private final ApiService api = ApiClient.get().create(ApiService.class);

    private <T> void enqueue(Call<T> call, MutableLiveData<Result<T>> live) {
        call.enqueue(new Callback<>() {
            @Override public void onResponse(Call<T> c, Response<T> r) {
                if (r.isSuccessful() && r.body()!=null) live.postValue(Result.success(r.body()));
                else live.postValue(Result.error("HTTP "+r.code(), null));
            }
            @Override public void onFailure(Call<T> c, Throwable t) {
                live.postValue(Result.error(t.getMessage(), null));
            }
        });
    }

    public LiveData<Result<PagedResult<AudiobookDto>>> getBooks(int skip, int take) {
        MutableLiveData<Result<PagedResult<AudiobookDto>>> live = new MutableLiveData<>();
        enqueue(api.getBooks(skip, take), live);
        return live;
    }

    public LiveData<Result<AudiobookDetailsDto>> getBook(String id) {
        MutableLiveData<Result<AudiobookDetailsDto>> live = new MutableLiveData<>();
        enqueue(api.getBook(id), live); return live;
    }

    public LiveData<Result<PagedResult<TimelineMarkerDto>>> getMarkers(String bookId, String partId, int skip, int take) {
        MutableLiveData<Result<PagedResult<TimelineMarkerDto>>> live = new MutableLiveData<>();
        enqueue(api.getMarkers(bookId, partId, skip, take), live); return live;
    }

    public LiveData<Result<TimelineMarkerDto>> createMarker(CreateMarkerRequest req) {
        MutableLiveData<Result<TimelineMarkerDto>> live = new MutableLiveData<>();
        enqueue(api.createMarker(req), live); return live;
    }

    public LiveData<Result<Boolean>> likeMarker(String markerId) {
        MutableLiveData<Result<Boolean>> live = new MutableLiveData<>();
        api.likeMarker(markerId).enqueue(new Callback<>() {
            @Override public void onResponse(Call<Void> call, Response<Void> response) {
                live.postValue(Result.success(response.isSuccessful()));
            }
            @Override public void onFailure(Call<Void> call, Throwable t) {
                live.postValue(Result.error(t.getMessage(), false));
            }
        });
        return live;
    }

    public LiveData<Result<PlaybackProgressDto>> getProgress(String bookId) {
        MutableLiveData<Result<PlaybackProgressDto>> live = new MutableLiveData<>();
        enqueue(api.getProgress(bookId), live); return live;
    }

    public LiveData<Result<PlaybackProgressDto>> upsertProgress(UpdateProgressRequest req) {
        MutableLiveData<Result<PlaybackProgressDto>> live = new MutableLiveData<>();
        enqueue(api.upsertProgress(req), live); return live;
    }
}
