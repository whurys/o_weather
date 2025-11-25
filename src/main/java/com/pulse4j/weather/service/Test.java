package com.pulse4j.weather.service;

import com.pulse4j.weather.model.DailyForecast;
import com.pulse4j.weather.model.WeatherData;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Test {

	private static WeatherService weatherService;
	private static WeatherData rawData;
	private static List<DailyForecast> weeklyForecast;
	private static DailyForecast currentDayForecast;

	public static void main(String[] args) {
		weatherService = new WeatherService();

		try {
			rawData = weatherService.fetchWeather();
			processWeatherData();

			if (currentDayForecast != null) {
				System.out.println("=== Current Weather in Brossard, QC ===");
				System.out.println("Date: " + currentDayForecast.getDate());
				System.out.println("MinTemp: " + currentDayForecast.getMinTemp());
				System.out.println("MaxTemp: " + currentDayForecast.getMaxTemp());
				System.out.println("Feels Like Min: " + currentDayForecast.getMinFeelsLike());
				System.out.println("Feels Like Max: " + currentDayForecast.getMaxFeelsLike());
				System.out.println("Precipitation Prob: " + currentDayForecast.getPrecipitationProb() + "%");
				System.out.println("Description: " + currentDayForecast.getWeatherDescription());
				System.out.println("---------------------------------------");

				System.out.println("=== 7-Day Forecast ===");
				for (DailyForecast forecast : weeklyForecast) {
					// Skip today as it's already shown
					if (forecast.getDate().equals(currentDayForecast.getDate()))
						continue;

					System.out.println(forecast.getDate() + " | " +
							forecast.getMinTemp() + "°C - " + forecast.getMaxTemp() + "°C | " +
							forecast.getWeatherDescription());
				}
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private static void processWeatherData() {
		weeklyForecast = new ArrayList<>();
		WeatherData.Daily daily = rawData.getDaily();

		if (daily != null && daily.getTime() != null) {
			for (int i = 0; i < daily.getTime().size(); i++) {
				LocalDate date = LocalDate.parse(daily.getTime().get(i));
				double maxTemp = daily.getTemperature2mMax().get(i);
				double minTemp = daily.getTemperature2mMin().get(i);
				double maxApparent = daily.getApparentTemperatureMax().get(i);
				double minApparent = daily.getApparentTemperatureMin().get(i);
				int precipProb = daily.getPrecipitationProbabilityMax().get(i);
				int code = daily.getWeatherCode().get(i);
				String desc = weatherService.getWeatherDescription(code);
				String icon = weatherService.getWeatherIcon(code);

				DailyForecast forecast = new DailyForecast(
						date, maxTemp, minTemp, maxApparent, minApparent, precipProb, desc, icon);
				weeklyForecast.add(forecast);
			}
		}

		if (!weeklyForecast.isEmpty()) {
			currentDayForecast = weeklyForecast.get(0);
		}
	}
}
