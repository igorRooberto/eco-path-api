package com.igor.EcoPathAPI.application.domain.port;

import com.igor.EcoPathAPI.application.domain.dto.coordinate.Coordinate;
import com.igor.EcoPathAPI.application.domain.model.WeatherMetrics;

import java.util.List;

public interface WeatherClient {

    List<WeatherMetrics> getCurrentWeather(List<Coordinate> coordinateList);
}
