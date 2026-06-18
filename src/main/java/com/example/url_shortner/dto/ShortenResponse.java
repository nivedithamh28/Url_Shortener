package com.example.url_shortner.dto;


import java.time.LocalDateTime;

public class ShortenResponse {
    private String shortUrl;
    private String originalUrl;
    private LocalDateTime createdAt;

    public ShortenResponse(String shortUrl, String originalUrl, LocalDateTime createdAt) {
        this.shortUrl = shortUrl;
        this.originalUrl = originalUrl;
        this.createdAt = createdAt;
    }

    public String getShortUrl() { return shortUrl; }
    public String getOriginalUrl() { return originalUrl; }
    public LocalDateTime getCreatedAt() { return createdAt; }
}
