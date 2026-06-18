package com.example.url_shortner.service;


import com.example.url_shortner.entity.UrlMapping;
import com.example.url_shortner.exception.ResourceNotFoundException;
import com.example.url_shortner.repository.UrlMappingRepository;
import com.example.url_shortner.util.Base62Converter;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class UrlShortenerService {

    private final UrlMappingRepository repository;

    public UrlShortenerService(UrlMappingRepository repository) {
        this.repository = repository;
    }

    @Transactional
    public UrlMapping shortenUrl(String originalUrl) {
        UrlMapping mapping = new UrlMapping();
        mapping.setOriginalUrl(originalUrl);
        
        // 1. Initial write creates a row, populating the auto-increment ID field via Postgres
        mapping = repository.save(mapping);

        // 2. Safely translate that reliable, completely unique database ID into a text short code
        String shortCode = Base62Converter.encode(mapping.getId());
        
        // 3. Update the tracking entry row with the short code
        mapping.setShortCode(shortCode);
        return repository.save(mapping);
    }

    @Transactional
public String getOriginalUrlAndIncrementClick(String shortCode) {
    UrlMapping mapping = repository.findByShortCode(shortCode)
            .orElseThrow(() -> new ResourceNotFoundException("Short URL not found for code: " + shortCode));
    
    mapping.setClickCount(mapping.getClickCount() + 1);
    repository.save(mapping);
    
    return mapping.getOriginalUrl();
}
}
