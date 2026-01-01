//package com.example.weather.config;
//
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//import org.springframework.web.cors.CorsConfiguration;
//import org.springframework.web.cors.UrlBasedCorsConfigurationSource;
//import org.springframework.web.filter.CorsFilter;
//
//import java.util.Arrays;
//
//@Configuration
//public class GlobalCorsConfig {
//    @Bean
//    public CorsFilter corsFilter() {
//        CorsConfiguration cfg = new CorsConfiguration();
//        // allow your dev origins (add more if needed)
//        cfg.setAllowedOrigins(Arrays.asList(
//                "http://localhost:5500",
//                "http://localhost:8080",
//                "http://localhost:64612"
//        ));
//        cfg.setAllowedHeaders(Arrays.asList("*"));
//        cfg.setAllowedMethods(Arrays.asList("*"));
//        cfg.setAllowCredentials(true);
//
//        UrlBasedCorsConfigurationSource src = new UrlBasedCorsConfigurationSource();
//        src.registerCorsConfiguration("/**", cfg);
//        return new CorsFilter(src);
//    }
//}
