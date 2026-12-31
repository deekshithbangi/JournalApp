package com.deekshith.journal.apiresponse;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class WeatherReponse {
    private Current current;

    @Getter
    @Setter
    public class Current {
        private int temperature;
        private List<String> weatherDescriptions;
        private int feelslike;
    }
}


