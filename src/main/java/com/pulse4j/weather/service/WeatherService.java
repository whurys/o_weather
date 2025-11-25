package com.pulse4j.weather.service;

import com.google.gson.Gson;
import com.pulse4j.weather.model.WeatherData;
import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class WeatherService {

    private static final String API_URL = "https://api.open-meteo.com/v1/forecast?latitude=45.4667&longitude=-73.4500&daily=weathercode,temperature_2m_max,temperature_2m_min,apparent_temperature_max,apparent_temperature_min,precipitation_probability_max&current_weather=true&timezone=America%2FToronto";
    private final HttpClient httpClient;
    private final Gson gson;

    public WeatherService() {
        this.httpClient = HttpClient.newHttpClient();
        this.gson = new Gson();
    }

    public WeatherData fetchWeather() {
        try {
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(API_URL))
                    .GET()
                    .build();

            HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());

            if (response.statusCode() == 200) {
                return gson.fromJson(response.body(), WeatherData.class);
            } else {
                throw new RuntimeException("Failed to fetch weather data: " + response.statusCode());
            }
        } catch (IOException | InterruptedException e) {
            throw new RuntimeException("Error fetching weather data", e);
        }
    }

    public String getWeatherDescription(int code) {
        switch (code) {
            case 0:
                return "Clear sky";
            case 1:
                return "Mainly clear";
            case 2:
                return "Partly cloudy";
            case 3:
                return "Overcast";
            case 45:
                return "Fog";
            case 48:
                return "Depositing rime fog";
            case 51:
                return "Light drizzle";
            case 53:
                return "Moderate drizzle";
            case 55:
                return "Dense drizzle";
            case 61:
                return "Slight rain";
            case 63:
                return "Moderate rain";
            case 65:
                return "Heavy rain";
            case 71:
                return "Slight snow fall";
            case 73:
                return "Moderate snow fall";
            case 75:
                return "Heavy snow fall";
            case 95:
                return "Thunderstorm";
            default:
                return "Unknown";
        }
    }

    public String getWeatherIcon(int code) {
        // Not really needed for console, but keeping it for compatibility
        return "";
    }
}
