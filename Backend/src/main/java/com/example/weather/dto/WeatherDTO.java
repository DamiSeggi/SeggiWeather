package com.example.weather.dto;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Current weather conditions for a city")
public record WeatherDTO(
        @Schema(description = "Name of the city", example = "Zurich")
        String city,

        @Schema(description = "Weather condition description", example = "Partly cloudy")
        String condition,

        @Schema(description = "Current temperature in degrees Celsius", example = "18.3")
        double temperature,

        @Schema(description = "Relative humidity in percent", example = "65")
        int humidity,

        @Schema(description = "Wind speed in meters per second", example = "3.2")
        double windSpeed
) {}
