package com.example.weather.dto;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Weather forecast for a single day")
public record DailyDTO(
        @Schema(description = "Date of the forecast", example = "2026-07-01")
        String date,

        @Schema(description = "Minimum temperature in degrees Celsius", example = "14.5")
        double minTemp,

        @Schema(description = "Maximum temperature in degrees Celsius", example = "23.8")
        double maxTemp,

        @Schema(description = "Weather condition description", example = "Partly cloudy")
        String condition
) {}
