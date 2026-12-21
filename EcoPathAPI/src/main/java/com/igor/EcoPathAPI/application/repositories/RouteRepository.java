package com.igor.EcoPathAPI.application.repositories;

import com.igor.EcoPathAPI.application.domain.entities.Route;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.UUID;

@Repository
public interface RouteRepository extends JpaRepository<Route, UUID> {
}
