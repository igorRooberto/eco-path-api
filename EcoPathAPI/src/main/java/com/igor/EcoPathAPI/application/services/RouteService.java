package com.igor.EcoPathAPI.application.services;

import com.igor.EcoPathAPI.application.domain.port.RoutingClient;
import com.igor.EcoPathAPI.application.domain.model.RouteMetrics;
import com.igor.EcoPathAPI.application.domain.dto.route.request.RouteRequestDTO;
import com.igor.EcoPathAPI.application.domain.dto.route.response.RouteResponseDTO;
import com.igor.EcoPathAPI.shared.exception.custom.NotFoundException;
import com.igor.EcoPathAPI.application.infrastructure.openRoute.dto.OpenRouteRequest;
import com.igor.EcoPathAPI.application.repositories.RouteCacheRepository;
import com.igor.EcoPathAPI.application.strategy.RouteStrategy;
import com.igor.EcoPathAPI.application.strategy.RouteStrategyFactory;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class RouteService {

    private final RoutingClient routingClient;
    private final RouteStrategyFactory routeStrategyFactory;
    private final RouteCacheRepository routeCacheRepository;

    public RouteResponseDTO simulateRoute(RouteRequestDTO routeRequestDTO) {

        RouteStrategy strategy = routeStrategyFactory.getStrategy(routeRequestDTO.profile());

        OpenRouteRequest openRouteRequest = strategy.buildRequest(routeRequestDTO.originCoordinates(), routeRequestDTO.destinationCoordinates());

        List<RouteMetrics> metrics = routingClient.calculateRouteMetrics(routeRequestDTO.profile(),openRouteRequest);

        if(metrics.isEmpty()){
            throw new NotFoundException("Nenhuma Rota Encontrada");
        }

        routeCacheRepository.saveAll(metrics);

        List<RouteResponseDTO.RouteSummaryDto> routeSummaryDtos = metrics.stream().map(metric ->
                new RouteResponseDTO.RouteSummaryDto(
                        metric.routeId(),
                        metric.distanceInMeters(),
                        metric.durationInSeconds(),
                        metric.geometry())).toList();

        return new RouteResponseDTO(
                routeRequestDTO.originName(),
                routeRequestDTO.destinationName(),
                routeSummaryDtos
        );
    }
}
