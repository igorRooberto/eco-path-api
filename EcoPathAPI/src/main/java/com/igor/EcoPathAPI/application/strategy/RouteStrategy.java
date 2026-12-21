package com.igor.EcoPathAPI.application.strategy;

import com.igor.EcoPathAPI.application.domain.dto.coordinate.Coordinate;
import com.igor.EcoPathAPI.application.domain.enums.MobilityProfile;
import com.igor.EcoPathAPI.application.infrastructure.openRoute.dto.OpenRouteRequest;

public interface RouteStrategy {

    OpenRouteRequest buildRequest(Coordinate originCoordinate, Coordinate destinationCoordinate);
    MobilityProfile getProfile();
}
