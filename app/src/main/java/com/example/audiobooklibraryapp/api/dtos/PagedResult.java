package com.example.audiobooklibraryapp.api.dtos;

import java.util.List;

public class PagedResult<T> { public List<T> items; public int total; public int skip; public int take; }
