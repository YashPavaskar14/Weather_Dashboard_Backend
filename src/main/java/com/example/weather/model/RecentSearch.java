//package com.example.weather.model;
//
//import jakarta.persistence.*;
//import java.time.LocalDateTime;
//
//@Entity
//@Table(name = "recent_searches")
//public class RecentSearch {
//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    private Long id;
//
//    private String cityName;
//
//    private LocalDateTime searchedAt;
//
//    private Double lat;
//    private Double lon;
//
//    public RecentSearch() {}
//
//    public RecentSearch(String cityName, LocalDateTime searchedAt, Double lat, Double lon) {
//        this.cityName = cityName;
//        this.searchedAt = searchedAt;
//        this.lat = lat;
//        this.lon = lon;
//    }
//
//    // getters and setters
//
//    public Long getId() { return id; }
//    public void setId(Long id) { this.id = id; }
//
//    public String getCityName() { return cityName; }
//    public void setCityName(String cityName) { this.cityName = cityName; }
//
//    public LocalDateTime getSearchedAt() { return searchedAt; }
//    public void setSearchedAt(LocalDateTime searchedAt) { this.searchedAt = searchedAt; }
//
//    public Double getLat() { return lat; }
//    public void setLat(Double lat) { this.lat = lat; }
//
//    public Double getLon() { return lon; }
//    public void setLon(Double lon) { this.lon = lon; }
//}

package com.example.weather.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "recent_searches")
public class RecentSearch {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // ✅ RENAMED
    @Column(nullable = false)
    private String city;

    private LocalDateTime searchedAt;

    private Double lat;
    private Double lon;

    public RecentSearch() {}

    public RecentSearch(String city, LocalDateTime searchedAt, Double lat, Double lon) {
        this.city = city;
        this.searchedAt = searchedAt;
        this.lat = lat;
        this.lon = lon;
    }

    // getters & setters

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    // ✅ IMPORTANT
    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public LocalDateTime getSearchedAt() {
        return searchedAt;
    }

    public void setSearchedAt(LocalDateTime searchedAt) {
        this.searchedAt = searchedAt;
    }

    public Double getLat() {
        return lat;
    }

    public void setLat(Double lat) {
        this.lat = lat;
    }

    public Double getLon() {
        return lon;
    }

    public void setLon(Double lon) {
        this.lon = lon;
    }
}

