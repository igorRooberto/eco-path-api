package com.igor.EcoPathAPI.application.controller;

import com.igor.EcoPathAPI.application.domain.dto.route.request.RouteRequestDTO;
import com.igor.EcoPathAPI.application.domain.dto.route.response.RouteResponseDTO;
import com.igor.EcoPathAPI.application.services.RouteService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/route")
public class RouteController {

    private final RouteService routeService;

    public RouteController(RouteService routeService) {
        this.routeService = routeService;
    }

    @PostMapping("/simulate")
    public ResponseEntity<RouteResponseDTO> simulateRoute(@RequestBody RouteRequestDTO routeRequestDTO) {
        RouteResponseDTO response = routeService.simulateRoute(routeRequestDTO);
        return ResponseEntity.ok().body(response);
    }
}



