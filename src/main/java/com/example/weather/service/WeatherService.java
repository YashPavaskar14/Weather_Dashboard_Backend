package com.example.weather.service;

import com.example.weather.client.OpenWeatherClient;
import com.example.weather.model.RecentSearch;
import com.example.weather.repository.RecentSearchRepository;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

import java.time.LocalDateTime;
import java.util.List;

//@Service
//public class WeatherService {
//
//    private final OpenWeatherClient client;
//    private final RecentSearchRepository recentSearchRepository;
//    private final ObjectMapper objectMapper;
//
//    public WeatherService(OpenWeatherClient client,
//                          RecentSearchRepository recentSearchRepository,
//                          ObjectMapper objectMapper) {
//        this.client = client;
//        this.recentSearchRepository = recentSearchRepository;
//        this.objectMapper = objectMapper;
//    }
//
//    /**
//     * Fetches weather JSON and stores a RecentSearch record with city name and coords (if present).
//     */
//    public Mono<String> getWeatherAndSave(String city) {
//        return client.fetchWeatherByCity(city)
//                .flatMap(rawJson -> {
//                    // Attempt to parse lat/lon and save recent search
//                    try {
//                        JsonNode root = objectMapper.readTree(rawJson);
//                        JsonNode coord = root.path("coord");
//                        Double lat = coord.has("lat") ? coord.get("lat").asDouble() : null;
//                        Double lon = coord.has("lon") ? coord.get("lon").asDouble() : null;
//                        RecentSearch rs = new RecentSearch(city, LocalDateTime.now(), lat, lon);
//                        recentSearchRepository.save(rs);
//                    } catch (Exception e) {
//                        // parsing failed - still return JSON
//                    }
//                    return Mono.just(rawJson);
//                });
//    }
//
//    public List<com.example.weather.model.RecentSearch> getRecentSearches() {
//        return recentSearchRepository.findTop10ByOrderBySearchedAtDesc();
//    }
//}


import com.example.weather.client.OpenWeatherClient;
import com.example.weather.model.RecentSearch;
import com.example.weather.repository.RecentSearchRepository;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class WeatherService {

    private final OpenWeatherClient client;
    private final RecentSearchRepository recentSearchRepository;
    private final ObjectMapper objectMapper;

    public WeatherService(OpenWeatherClient client,
                          RecentSearchRepository recentSearchRepository,
                          ObjectMapper objectMapper) {
        this.client = client;
        this.recentSearchRepository = recentSearchRepository;
        this.objectMapper = objectMapper;
    }

    // ✅ FETCH WEATHER + SAVE SEARCH
    public Mono<String> getWeatherAndSave(String city) {

        if (city == null || city.trim().isEmpty()) {
            return Mono.error(new IllegalArgumentException("City name cannot be empty"));
        }

        return client.fetchWeatherByCity(city.trim())
                .flatMap(rawJson -> {
                    try {
                        JsonNode root = objectMapper.readTree(rawJson);
                        JsonNode coord = root.path("coord");

                        Double lat = coord.has("lat") ? coord.get("lat").asDouble() : null;
                        Double lon = coord.has("lon") ? coord.get("lon").asDouble() : null;

                        RecentSearch rs = new RecentSearch(
                                city.trim(),
                                LocalDateTime.now(),
                                lat,
                                lon
                        );
                        recentSearchRepository.save(rs);

                    } catch (Exception e) {
                        System.err.println("Failed to parse weather JSON: " + e.getMessage());
                    }

                    return Mono.just(rawJson);
                })
                .onErrorResume(ex ->
                        Mono.error(new RuntimeException("City not found"))
                );
    }

    // ✅ GET RECENT SEARCHES
    public List<RecentSearch> getRecentSearches() {
        return recentSearchRepository.findTop10ByOrderBySearchedAtDesc();
    }

    // ✅ DELETE ONE RECENT SEARCH  ← FIX FOR YOUR ERROR
    public void deleteRecentSearch(Long id) {
        recentSearchRepository.deleteById(id);
    }

    // ✅ DELETE ALL RECENT SEARCHES  ← FIX FOR YOUR ERROR
    public void clearAllRecentSearches() {
        recentSearchRepository.deleteAll();
    }


}


