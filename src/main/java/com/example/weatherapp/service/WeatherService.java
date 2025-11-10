package com.example.weatherapp.service;

import com.example.weatherapp.model.WeatherResponse;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class WeatherService {

    @Value("${weather.api.key}")
    private String apikey;

    @Value("${weather.api.url}")
    private String apiUrl;


    public WeatherResponse getWeather(String city){

        String Url = apiUrl +"?key=" + apikey + "&q=" + city;

        RestTemplate rt = new RestTemplate();

        String response = rt.getForObject(Url,String.class);

        JSONObject json = new JSONObject(response);
        String cityName = json.getJSONObject("location").getString("name");
        JSONObject current = json.getJSONObject("current");
        double temperature = current.getDouble("temp_c");
        int humidity = current.getInt("humidity");
        String description = current.getJSONObject("condition").getString("text");

        WeatherResponse wr = new WeatherResponse();
        wr.setCityName(cityName);
        wr.setTemperature(temperature);
        wr.setHumidity(humidity);
        wr.setWeatherDescription(description);

        return wr;

    }
}

