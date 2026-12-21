package com.igor.EcoPathAPI.application.domain.port;

import com.igor.EcoPathAPI.application.domain.model.RouteMetrics;
import com.igor.EcoPathAPI.application.domain.enums.MobilityProfile;
import com.igor.EcoPathAPI.application.infrastructure.openRoute.dto.OpenRouteRequest;

import java.util.List;

public interface RoutingClient {

    List<RouteMetrics> calculateRouteMetrics(MobilityProfile mobilityProfile,OpenRouteRequest openRouteRequest);
}
