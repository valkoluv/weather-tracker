package com.valkoluv.weather_tracker.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class WeatherService {

    @Value("${weather.api.key}")
    private String apiKey;

    @Value("${weather.api.url}")
    private String apiUrl;

    private final RestTemplate restTemplate = new RestTemplate();

    public String getCurrentWeather(String city) {
        String url = String.format("%s/weather?q=%s&appid=%s&units=metric&lang=ua", apiUrl, city, apiKey);
        return restTemplate.getForObject(url, String.class);
    }

    public String getForecast(String city) {
        String url = String.format("%s/forecast?q=%s&appid=%s&units=metric&lang=ua", apiUrl, city, apiKey);
        return restTemplate.getForObject(url, String.class);
    }
}