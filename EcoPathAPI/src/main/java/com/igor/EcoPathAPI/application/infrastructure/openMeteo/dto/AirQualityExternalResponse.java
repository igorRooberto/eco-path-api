package com.igor.EcoPathAPI.application.infrastructure.openMeteo.dto;

public record AirQualityExternalResponse(Current current) {

    public record Current (int european_aqi){}
}
