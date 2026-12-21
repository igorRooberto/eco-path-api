package com.igor.EcoPathAPI.application.domain.dto.route.response;

import lombok.Builder;

import java.util.List;

@Builder
public record RouteResponseDTO(

        String originName,
        String destinationName,
        List<RouteSummaryDto> routesInfoDto
) {

    public record RouteSummaryDto(
            String routeId,
            int distanceInMeters,
            int durationInSeconds,
            String geometry
    ){}


}
