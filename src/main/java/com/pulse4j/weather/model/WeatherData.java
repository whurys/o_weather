package com.pulse4j.weather.model;

import com.google.gson.annotations.SerializedName;
import java.util.List;

public class WeatherData {

    @SerializedName("daily")
    private Daily daily;

    @SerializedName("current_weather")
    private CurrentWeather currentWeather;

    public Daily getDaily() {
        return daily;
    }

    public void setDaily(Daily daily) {
        this.daily = daily;
    }

    public CurrentWeather getCurrentWeather() {
        return currentWeather;
    }

    public void setCurrentWeather(CurrentWeather currentWeather) {
        this.currentWeather = currentWeather;
    }

    public static class Daily {
        @SerializedName("time")
        private List<String> time;

        @SerializedName("temperature_2m_max")
        private List<Double> temperature2mMax;

        @SerializedName("temperature_2m_min")
        private List<Double> temperature2mMin;

        @SerializedName("apparent_temperature_max")
        private List<Double> apparentTemperatureMax;

        @SerializedName("apparent_temperature_min")
        private List<Double> apparentTemperatureMin;

        @SerializedName("precipitation_probability_max")
        private List<Integer> precipitationProbabilityMax;

        @SerializedName("weathercode")
        private List<Integer> weatherCode;

        public List<String> getTime() {
            return time;
        }

        public void setTime(List<String> time) {
            this.time = time;
        }

        public List<Double> getTemperature2mMax() {
            return temperature2mMax;
        }

        public void setTemperature2mMax(List<Double> temperature2mMax) {
            this.temperature2mMax = temperature2mMax;
        }

        public List<Double> getTemperature2mMin() {
            return temperature2mMin;
        }

        public void setTemperature2mMin(List<Double> temperature2mMin) {
            this.temperature2mMin = temperature2mMin;
        }

        public List<Double> getApparentTemperatureMax() {
            return apparentTemperatureMax;
        }

        public void setApparentTemperatureMax(List<Double> apparentTemperatureMax) {
            this.apparentTemperatureMax = apparentTemperatureMax;
        }

        public List<Double> getApparentTemperatureMin() {
            return apparentTemperatureMin;
        }

        public void setApparentTemperatureMin(List<Double> apparentTemperatureMin) {
            this.apparentTemperatureMin = apparentTemperatureMin;
        }

        public List<Integer> getPrecipitationProbabilityMax() {
            return precipitationProbabilityMax;
        }

        public void setPrecipitationProbabilityMax(List<Integer> precipitationProbabilityMax) {
            this.precipitationProbabilityMax = precipitationProbabilityMax;
        }

        public List<Integer> getWeatherCode() {
            return weatherCode;
        }

        public void setWeatherCode(List<Integer> weatherCode) {
            this.weatherCode = weatherCode;
        }
    }

    public static class CurrentWeather {
        @SerializedName("temperature")
        private Double temperature;

        @SerializedName("weathercode")
        private Integer weatherCode;

        @SerializedName("time")
        private String time;

        public Double getTemperature() {
            return temperature;
        }

        public void setTemperature(Double temperature) {
            this.temperature = temperature;
        }

        public Integer getWeatherCode() {
            return weatherCode;
        }

        public void setWeatherCode(Integer weatherCode) {
            this.weatherCode = weatherCode;
        }

        public String getTime() {
            return time;
        }

        public void setTime(String time) {
            this.time = time;
        }
    }
}
