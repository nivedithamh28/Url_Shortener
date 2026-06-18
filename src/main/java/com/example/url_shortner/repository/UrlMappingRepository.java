package com.example.url_shortner.repository;


import org.springframework.data.jpa.repository.JpaRepository;

import com.example.url_shortner.entity.UrlMapping;

import java.util.Optional;

public interface UrlMappingRepository extends JpaRepository<UrlMapping, Long> {
    Optional<UrlMapping> findByShortCode(String shortCode);
}
