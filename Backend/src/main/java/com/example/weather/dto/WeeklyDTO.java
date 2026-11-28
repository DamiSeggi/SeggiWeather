package com.example.weather.dto;

import java.util.List;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Weekly weather forecast for a city")
public record WeeklyDTO(
        @Schema(description = "Name of the city", example = "Zurich")
        String city,

        @Schema(description = "List of daily forecasts for the upcoming week")
        List<DailyDTO> forecast
) {}
