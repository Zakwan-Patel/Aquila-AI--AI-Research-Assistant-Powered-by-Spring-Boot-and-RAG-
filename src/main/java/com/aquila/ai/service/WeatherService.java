package com.aquila.ai.service;

import com.aquila.ai.constants.Unit;
import com.aquila.ai.model.WeatherRequest;
import com.aquila.ai.model.WeatherResponse;
import org.springframework.stereotype.Component;

@Component
public class WeatherService {

    public WeatherResponse currentWeather(WeatherRequest request) {
        return new WeatherResponse(30.0, Unit.C);
    }
}

