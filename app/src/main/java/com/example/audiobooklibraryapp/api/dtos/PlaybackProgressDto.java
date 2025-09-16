package com.example.audiobooklibraryapp.api.dtos;

public class PlaybackProgressDto {
    public String audiobookId; public String partId; public int positionMs;
    public boolean isCompleted; public String updatedAtUtc;
}
