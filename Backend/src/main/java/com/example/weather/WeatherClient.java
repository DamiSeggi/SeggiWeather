package com.example.weather;

import java.io.IOException;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneOffset;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import com.example.weather.dto.DailyDTO;
import com.example.weather.dto.TempDTO;
import com.example.weather.dto.WeatherDTO;
import com.example.weather.dto.WeeklyDTO;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;

@Component
public class WeatherClient {
    // API Key from application.properties
    @Value("${weather.api.key}") 
    private String apiKey;
    // Base URL of endpoint
    private final String baseUrl = "https://api.openweathermap.org/";
    // OkHttp Client
    private final OkHttpClient client = new OkHttpClient();

    public WeatherDTO getCurrentWeather(String city) throws IOException {
        Request request = new Request.Builder()
                .url(baseUrl + "data/2.5/weather?q=" + city + "&appid=" + apiKey + "&units=metric")
                .get()
                .build();

        try (Response response = client.newCall(request).execute()) {
            if (!response.isSuccessful()) {
                throw new IOException("Unexpected code " + response);
            }

            ObjectMapper mapper = new ObjectMapper();
            JsonNode root = mapper.readTree(response.body().string());
            double temp = root.get("main").get("temp").asDouble();
            String condition = root.get("weather").get(0).get("main").asText();
            int humidity = root.get("main").get("humidity").asInt();
            double windSpeed = root.get("wind").get("speed").asDouble();

            return new WeatherDTO(city, condition, temp, humidity, windSpeed);
        }
    }
    
    public TempDTO getCurrentTemp(String city) throws IOException {
        Request request = new Request.Builder()
                .url(baseUrl + "data/2.5/weather?q=" + city + "&appid=" + apiKey + "&units=metric")
                .get()
                .build();

        try (Response response = client.newCall(request).execute()) {
            if (!response.isSuccessful()) {
                throw new IOException("Unexpected code " + response);
            }

            ObjectMapper mapper = new ObjectMapper();
            JsonNode root = mapper.readTree(response.body().string());
            double temp = root.get("main").get("temp").asDouble();

            return new TempDTO(city, temp);
        }
    }

    public WeeklyDTO getWeekForecast(String city) throws IOException {
        Request request = new Request.Builder()
                .url(baseUrl + "data/2.5/forecast?q=" + city + "&appid=" + apiKey + "&units=metric")
                .get()
                .build();

        try (Response response = client.newCall(request).execute()) {
            if (!response.isSuccessful()) {
                throw new IOException("Unexpected code " + response);
            }

            ObjectMapper mapper = new ObjectMapper();
            JsonNode root = mapper.readTree(response.body().string());
            JsonNode list = root.get("list");

            Map<String, DailyDTO> daysMap = new TreeMap<>();

            for (JsonNode forecast : list) {
                long dt = forecast.get("dt").asLong();
                LocalDate date = Instant.ofEpochSecond(dt).atZone(ZoneOffset.UTC).toLocalDate();
                String dateStr = date.toString(); // ISO-8601 YYYY-MM-DD

                double tempMin = forecast.get("main").get("temp_min").asDouble();
                double tempMax = forecast.get("main").get("temp_max").asDouble();
                String condition = forecast.get("weather").get(0).get("main").asText();

                if (!daysMap.containsKey(dateStr)) {
                    daysMap.put(
                        dateStr,
                        new DailyDTO(dateStr, tempMin, tempMax, condition)
                    );
                } else {
                    DailyDTO existing = daysMap.get(dateStr);
                    daysMap.put(
                        dateStr,
                        new DailyDTO(
                            dateStr,
                            Math.min(existing.minTemp(), tempMin),
                            Math.max(existing.maxTemp(), tempMax),
                            existing.condition()
                        )
                    );
                }
            }

            List<DailyDTO> days = new ArrayList<>(daysMap.values());
            return new WeeklyDTO(city, days);
        }
    }
}
