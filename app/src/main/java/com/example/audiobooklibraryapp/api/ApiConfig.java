package com.example.audiobooklibraryapp.api;

public final class ApiConfig {
    private ApiConfig(){}
    // Для эмулятора:
    public static final String BASE_URL = "http://10.0.2.2:8080/";
    // Если запускать на реальном устройстве: поменять на IP машины
    public static final String DEMO_USER_ID = "00000000-0000-0000-0000-000000000001";
}
