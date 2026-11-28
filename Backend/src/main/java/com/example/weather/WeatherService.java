package com.example.weather;

import org.springframework.stereotype.Service;

import com.example.weather.dto.TempDTO;
import com.example.weather.dto.WeatherDTO;
import com.example.weather.dto.WeeklyDTO;

@Service
public class WeatherService {
    private final WeatherClient client;
    
    public WeatherService(WeatherClient client) {
        this.client = client;
    }

    public WeatherDTO getCurrentWeather(String city) {
        return client.getCurrentWeather(city);
    }
    
    public TempDTO getCurrentTemp(String city) {
        return client.getCurrentTemp(city);
    }

    public WeeklyDTO getWeekForecast(String city) {
        return client.getWeekForecast(city);
    }
}
