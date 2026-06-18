package com.example.url_shortner.controller;


import com.example.url_shortner.dto.ShortenRequest;
import com.example.url_shortner.dto.ShortenResponse;
import com.example.url_shortner.entity.UrlMapping;
import com.example.url_shortner.service.UrlShortenerService;

import jakarta.validation.Valid;

import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1")
public class UrlShortenerController {

    private final UrlShortenerService service;

    public UrlShortenerController(UrlShortenerService service) {
        this.service = service;
    }

    @PostMapping("/shorten")
    public ResponseEntity<ShortenResponse> shortenUrl(@Valid @RequestBody ShortenRequest request) {
        // Direct workload parsing to Service instance
        UrlMapping mapping = service.shortenUrl(request.getOriginalUrl());
        
        // Construct standard localized URL format output
        String fullShortUrl = "http://localhost:8080/" + mapping.getShortCode();
        
        ShortenResponse response = new ShortenResponse(
                fullShortUrl, 
                mapping.getOriginalUrl(), 
                mapping.getCreatedAt()
        );
        
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{shortCode}")
public ResponseEntity<Void> redirectToOriginalUrl(@PathVariable String shortCode) {
    String originalUrl = service.getOriginalUrlAndIncrementClick(shortCode);
    
    // We send an HTTP 302 Found status code along with the Location header
    return ResponseEntity.status(HttpStatus.FOUND)
            .header(HttpHeaders.LOCATION, originalUrl)
            .build();
}
}
