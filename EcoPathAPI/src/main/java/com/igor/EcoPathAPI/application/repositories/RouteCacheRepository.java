package com.igor.EcoPathAPI.application.repositories;

import com.igor.EcoPathAPI.application.domain.model.RouteMetrics;

import java.util.List;
import java.util.Optional;

public interface RouteCacheRepository {

    void save(RouteMetrics routeMetrics);

    void saveAll(List<RouteMetrics> routeMetricsList);

    Optional<RouteMetrics> findById(String id);
}
