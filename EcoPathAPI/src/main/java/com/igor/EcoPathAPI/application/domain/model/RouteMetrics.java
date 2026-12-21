package com.igor.EcoPathAPI.application.domain.model;

public record RouteMetrics(
        String routeId,
        int distanceInMeters,
        int durationInSeconds,
        String geometry
) {
}
