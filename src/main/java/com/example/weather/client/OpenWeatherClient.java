package com.example.weather.client;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

@Component
public class OpenWeatherClient {

    private final WebClient webClient;
    private final String apiKey;
    private final String baseUrl;

    public OpenWeatherClient(@Value("${openweather.api.url}") String baseUrl,
                             @Value("${openweather.api.key}") String apiKey,
                             WebClient.Builder webClientBuilder) {
        this.baseUrl = baseUrl;
        this.apiKey = apiKey;
        this.webClient = webClientBuilder.baseUrl(baseUrl).build();
    }

    /**
     * Fetch weather data from OpenWeather for a city name.
     * Returns raw JSON as String (we'll forward it to clients).
     */
    public Mono<String> fetchWeatherByCity(String city) {
        return webClient.get()
                .uri(uriBuilder -> uriBuilder
                        .queryParam("q", city)
                        .queryParam("appid", apiKey)
                        .queryParam("units", "metric")
                        .build())
                .retrieve()
                .bodyToMono(String.class);
    }
}
