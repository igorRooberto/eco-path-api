package com.igor.EcoPathAPI.application.domain.model;

import com.igor.EcoPathAPI.application.domain.enums.AirQualityStatus;

public record WeatherMetrics(
        double temperature,
        double windSpeed,
        int weatherCode,
        int aqi,
        AirQualityStatus airQualityStatus
) {
}
