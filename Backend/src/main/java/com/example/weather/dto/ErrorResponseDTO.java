package com.example.weather.dto;

import java.time.Instant;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Standardized error response")
public record ErrorResponseDTO(
        @Schema(description = "HTTP status code", example = "404")
        int status,

        @Schema(description = "Error description or category", example = "Not Found")
        String error,

        @Schema(description = "Detailed error message", example = "City not found: Atlantis")
        String message,

        @Schema(description = "Timestamp of the error", example = "2026-11-28T13:55:00Z")
        Instant timestamp
) {}
