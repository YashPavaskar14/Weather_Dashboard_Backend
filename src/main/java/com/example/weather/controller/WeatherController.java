//package com.example.weather.controller;
//
//import com.example.weather.model.RecentSearch;
//import com.example.weather.service.WeatherService;
//import org.springframework.beans.factory.annotation.Value;
//import org.springframework.http.MediaType;
//import org.springframework.web.bind.annotation.*;
//import reactor.core.publisher.Mono;
//
//import java.util.List;
//
//@RestController
//@RequestMapping("/api")
//@CrossOrigin(origins = "${app.cors.allowed-origins}")
//public class WeatherController {
//
//    private final WeatherService weatherService;
//
//    public WeatherController(WeatherService weatherService) {
//        this.weatherService = weatherService;
//    }
//
//    /**
//     * Proxy endpoint: /api/weather?q={city}
//     * returns OpenWeather JSON.
//     */
//    @GetMapping(value = "/weather", produces = MediaType.APPLICATION_JSON_VALUE)
//    public Mono<String> getWeather(@RequestParam("city") String city) {
//        return weatherService.getWeatherAndSave(city);
//    }
//
//    /**
//     * Get recent searches (top 10 latest).
//     */
//    @GetMapping("/recent")
//    public List<RecentSearch> getRecent() {
//        return weatherService.getRecentSearches();
//    }
//}


package com.example.weather.controller;

import com.example.weather.model.RecentSearch;
import com.example.weather.service.WeatherService;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

import java.util.List;

//@RestController
//@RequestMapping("/api/weather")
//public class WeatherController {
//
//    private final WeatherService weatherService;
//
//    public WeatherController(WeatherService weatherService) {
//        this.weatherService = weatherService;
//    }
//
//    /**
//     * GET /api/weather?city=London
//     * Returns OpenWeather JSON
//     */
//    @GetMapping(produces = MediaType.APPLICATION_JSON_VALUE)
//    public Mono<ResponseEntity<String>> getWeather(
//            @RequestParam("city") String city
//    ) {
//        return weatherService.getWeatherAndSave(city)
//                .map(ResponseEntity::ok)
//                .onErrorResume(ex ->
//                        Mono.just(
//                                ResponseEntity
//                                        .badRequest()
//                                        .body("{\"error\":\"City not found. Please enter a valid city name.\"}")
//                        )
//                );
//    }
//
//    /**
//     * GET /api/weather/recent
//     * Returns last 10 searches
//     */
//    @GetMapping("/recent")
//    public ResponseEntity<List<RecentSearch>> getRecentSearches() {
//        return ResponseEntity.ok(weatherService.getRecentSearches());
//    }
//
//    /**
//     * DELETE /api/weather/recent/{id}
//     * Delete a single recent search
//     */
//    @DeleteMapping("/recent/{id}")
//    public ResponseEntity<Void> deleteRecentSearch(@PathVariable Long id) {
//        weatherService.deleteRecentSearch(id);
//        return ResponseEntity.noContent().build();
//    }
//
//    /**
//     * DELETE /api/weather/recent
//     * Clear all recent searches
//     */
//    @DeleteMapping("/recent")
//    public ResponseEntity<Void> clearAllRecentSearches() {
//        weatherService.clearAllRecentSearches();
//        return ResponseEntity.noContent().build();
//    }
//}
@RestController
@RequestMapping("/api/weather")
public class WeatherController {

    private final WeatherService weatherService;

    public WeatherController(WeatherService weatherService) {
        this.weatherService = weatherService;
    }

    // GET /api/weather?city=London
    @GetMapping
    public Mono<String> getWeather(@RequestParam String city) {
        return weatherService.getWeatherAndSave(city);
    }

    // GET /api/weather/recent
    @GetMapping("/recent")
    public List<RecentSearch> getRecentSearches() {
        return weatherService.getRecentSearches();
    }

    // DELETE /api/weather/recent/{id}
    @DeleteMapping("/recent/{id}")
    public ResponseEntity<Void> deleteRecentSearch(@PathVariable Long id) {
        weatherService.deleteRecentSearch(id);
        return ResponseEntity.noContent().build();
    }

    // ✅ DELETE /api/weather/recent  ← THIS WAS MISSING
    @DeleteMapping("/recent")
    public ResponseEntity<Void> clearAllRecentSearches() {
        weatherService.clearAllRecentSearches();
        return ResponseEntity.noContent().build();
    }
}


