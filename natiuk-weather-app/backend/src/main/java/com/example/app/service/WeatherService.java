package com.example.app.service;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import com.example.app.dto.WeatherDto;

@Service
public class WeatherService {

    @Value("${weather.api.key}")
    private String apiKey;

    private final RestClient restClient;

    public WeatherService() {
        this.restClient = RestClient.create();
    }

    @SuppressWarnings("unchecked")
    public WeatherDto getWeatherForCity(double lat, double lon) {
        String url = "https://api.openweathermap.org/data/3.0/onecall?lat={lat}&lon={lon}&exclude={exclude}&appid={appid}&units={units}";

        try {
            Map<String, Object> response = restClient.get()
                .uri(url, lat, lon, "minutely,hourly,alerts", apiKey, "imperial")
                .retrieve()
                .body(Map.class);

            return mapResponseToDto(response);

        } catch (Exception e) {
            throw new RuntimeException("Error fetching data for: " + lat + " " + lon, e);
        }
    }

    private WeatherDto mapResponseToDto(Map<String, Object> response) {
        if (response == null || !response.containsKey("current")) {
            throw new RuntimeException("Invalid response format from weather API");
        }

        Map<String, Object> current = (Map<String, Object>)response.get("current");

        double temp = ((Number)current.get("temp")).doubleValue();
        int humidity = ((Number)current.get("humidity")).intValue();

        String description = "N/A";
        List<Map<String, Object>> weatherList = (List<Map<String, Object>>)current.get("weather");
        if (weatherList != null && !weatherList.isEmpty()) {
            description = (String)weatherList.get(0).get("description");
        }

        WeatherDto weatherDto = new WeatherDto();
        weatherDto.setTemperature(temp);
        weatherDto.setHumidity(humidity);
        weatherDto.setDescription(description);

        return weatherDto;
    }
}
