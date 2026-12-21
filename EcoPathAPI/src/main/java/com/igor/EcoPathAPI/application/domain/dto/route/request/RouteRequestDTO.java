package com.igor.EcoPathAPI.application.domain.dto.route.request;

import com.igor.EcoPathAPI.application.domain.enums.MobilityProfile;
import com.igor.EcoPathAPI.application.domain.dto.coordinate.Coordinate;

public record RouteRequestDTO(
        String originName,
        String destinationName,
        MobilityProfile profile,
        Coordinate originCoordinates,
        Coordinate destinationCoordinates
) {
}
