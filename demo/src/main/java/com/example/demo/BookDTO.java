package com.example.demo;

public record BookDTO(
        String title,
        String author,
        String genre,
        int pages,
        int publishedYear
){};
