package com.example.weather;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.io.IOException;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.example.weather.dto.DailyDTO;
import com.example.weather.dto.TempDTO;
import com.example.weather.dto.WeatherDTO;
import com.example.weather.dto.WeeklyDTO;

@ExtendWith(MockitoExtension.class)
public class WeatherServiceTest {
    
    @Mock
    WeatherClient client;

    @InjectMocks
    WeatherService service;
    
    @Test
    void getCurrentWeather_test() throws IOException {
        WeatherDTO dto = new WeatherDTO("a", "rain", 10.0, 10, 10.0);

        when(client.getCurrentWeather("a")).thenReturn(dto);

        WeatherDTO result = service.getCurrentWeather("a");

        assertEquals(dto.city(), result.city());
        assertEquals(dto.condition(), result.condition());
        assertEquals(dto.temperature(), result.temperature());
        assertEquals(dto.humidity(), result.humidity());
        assertEquals(dto.windSpeed(), result.windSpeed());
        verify(client).getCurrentWeather("a");
    }

    @Test
    void getCurrentWeather_shouldThrowRuntimeException() throws IOException {
        when(client.getCurrentWeather("a")).thenThrow(IOException.class);

        assertThrows(RuntimeException.class, () -> {
            service.getCurrentWeather("a");
        });
    }

    @Test
    void getCurrentTemp_test() throws IOException {
        TempDTO dto = new TempDTO("a", 10.0);

        when(client.getCurrentTemp("a")).thenReturn(dto);

        TempDTO result = service.getCurrentTemp("a");

        assertEquals(dto.city(), result.city());
        assertEquals(dto.temp(), result.temp());
        verify(client).getCurrentTemp("a");
    }

    @Test
    void getCurrentTemp_shouldThrowRuntimeException() throws IOException {
        when(client.getCurrentTemp("a")).thenThrow(IOException.class);

        assertThrows(RuntimeException.class, () -> {
            service.getCurrentTemp("a");
        });
    }

    @Test
    void getWeekForecast_test() throws IOException {

        List<DailyDTO> forecast = List.of(
                new DailyDTO("2026-01-01", 1.0, 5.0, "sun"),
                new DailyDTO("2026-01-02", 2.0, 6.0, "rain"),
                new DailyDTO("2026-01-03", 3.0, 7.0, "cloudy"),
                new DailyDTO("2026-01-04", 4.0, 8.0, "sun"),
                new DailyDTO("2026-01-05", 5.0, 9.0, "rain"),
                new DailyDTO("2026-01-06", 6.0, 10.0, "storm")
        );

        WeeklyDTO dto = new WeeklyDTO("a", forecast);

        when(client.getWeekForecast("a")).thenReturn(dto);

        WeeklyDTO result = service.getWeekForecast("a");

        assertEquals(dto.city(), result.city());

        assertEquals(dto.forecast().size(), result.forecast().size());

        assertEquals(
                dto.forecast().get(0).date(),
                result.forecast().get(0).date()
        );

        assertEquals(
                dto.forecast().get(0).minTemp(),
                result.forecast().get(0).minTemp()
        );

        assertEquals(
                dto.forecast().get(0).condition(),
                result.forecast().get(0).condition()
        );

        verify(client).getWeekForecast("a");
    }

    @Test
    void getWeekForecast_shouldThrowRuntimeException() throws IOException {
        when(client.getWeekForecast("a")).thenThrow(IOException.class);

        assertThrows(RuntimeException.class, () -> {
            service.getWeekForecast("a");
        });
    }

}
