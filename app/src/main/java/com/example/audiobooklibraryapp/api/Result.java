package com.example.audiobooklibraryapp.api;

public class Result<T> {
    public final boolean ok; public final T data; public final String error;
    private Result(boolean ok, T data, String error){ this.ok=ok; this.data=data; this.error=error; }
    public static <T> Result<T> success(T data){ return new Result<>(true,data,null); }
    public static <T> Result<T> error(String err, T data){ return new Result<>(false,data,err); }
}
