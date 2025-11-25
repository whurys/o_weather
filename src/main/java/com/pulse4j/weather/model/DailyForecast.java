package com.pulse4j.weather.model;

import java.time.LocalDate;

public class DailyForecast {
    private LocalDate date;
    private double maxTemp;
    private double minTemp;
    private double maxFeelsLike;
    private double minFeelsLike;
    private int precipitationProb;
    private String weatherDescription;
    private String icon;

    public DailyForecast(LocalDate date, double maxTemp, double minTemp, double maxFeelsLike, double minFeelsLike,
            int precipitationProb, String weatherDescription, String icon) {
        this.date = date;
        this.maxTemp = maxTemp;
        this.minTemp = minTemp;
        this.maxFeelsLike = maxFeelsLike;
        this.minFeelsLike = minFeelsLike;
        this.precipitationProb = precipitationProb;
        this.weatherDescription = weatherDescription;
        this.icon = icon;
    }

    public LocalDate getDate() {
        return date;
    }

    public double getMaxTemp() {
        return maxTemp;
    }

    public double getMinTemp() {
        return minTemp;
    }

    public double getMaxFeelsLike() {
        return maxFeelsLike;
    }

    public double getMinFeelsLike() {
        return minFeelsLike;
    }

    public int getPrecipitationProb() {
        return precipitationProb;
    }

    public String getWeatherDescription() {
        return weatherDescription;
    }

    public String getIcon() {
        return icon;
    }

    @Override
    public String toString() {
        return "Date: " + date +
                ", Max: " + maxTemp +
                ", Min: " + minTemp +
                ", Desc: " + weatherDescription;
    }
}
