package com.example.audiobooklibraryapp.api.dtos;

public class UpdateProgressRequest {
    public String audiobookId; public String partId;
    public int positionMs; public boolean isCompleted;
}
