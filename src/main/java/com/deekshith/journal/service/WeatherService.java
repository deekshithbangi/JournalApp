package com.deekshith.journal.service;

import com.deekshith.journal.apiresponse.WeatherReponse;
import com.deekshith.journal.cache.AppCache;
import com.deekshith.journal.contants.Placeholders;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class WeatherService {
    @Value("${weather.api}")
    private String apiKey;

    @Autowired
    private RestTemplate restTemplate;

    @Autowired
    private AppCache appCache;

    public WeatherReponse getWeather(String city) {
        String finalAPI = appCache.secrets.get("weather.api").replace(Placeholders.apiKey, apiKey).replace(Placeholders.city, city);
        ResponseEntity<WeatherReponse> response = restTemplate.exchange(
                finalAPI, HttpMethod.GET, null, WeatherReponse.class);
        return response.getBody();
    }
}