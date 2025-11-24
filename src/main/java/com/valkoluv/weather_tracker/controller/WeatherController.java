package com.valkoluv.weather_tracker.controller;

import com.valkoluv.weather_tracker.service.WeatherService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/weather")
public class WeatherController {

    private final WeatherService weatherService;

    public WeatherController(WeatherService weatherService) {
        this.weatherService = weatherService;
    }
    @GetMapping("/current")
    public String getCurrent(@RequestParam String city) {
        return weatherService.getCurrentWeather(city);
    }

    @GetMapping("/forecast")
    public String getForecast(@RequestParam String city) {
        return weatherService.getForecast(city);
    }
}
