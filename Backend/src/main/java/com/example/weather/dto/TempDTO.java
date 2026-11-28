package com.example.weather.dto;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Current temperature for a city")
public record TempDTO(
        @Schema(description = "Name of the city", example = "Zurich")
        String city,

        @Schema(description = "Current temperature in degrees Celsius", example = "18.3")
        double temp
) {}
