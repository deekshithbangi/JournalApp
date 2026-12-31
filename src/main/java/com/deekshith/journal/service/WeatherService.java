package com.deekshith.journal.service;

import com.deekshith.journal.apiresponse.WeatherReponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class WeatherService {
    @Value("${weather.api}")
    private String WEATHER_API_KEY;
    private static final String API = "https://api.apilayer.net/weatherstack/current?access_key=WEATHER_API_KEY&query=CITY";

    @Autowired
    private RestTemplate restTemplate;

    public WeatherReponse getWeather(String city) {
        String finalAPI = API.replace("WEATHER_API_KEY", WEATHER_API_KEY).replace("CITY", city);
        ResponseEntity<WeatherReponse> response = restTemplate.exchange(
                finalAPI, HttpMethod.GET, null, WeatherReponse.class);
        return response.getBody();
    }
}