package com.example.weatherapp.model;

public class WeatherResponse {
    private  String CityName;
    private double Temperature;
    private int humidity;
    private String WeatherDescription;

    public String getCityName() {
        return CityName;
    }

    public void setCityName(String cityname) {
        CityName = cityname;
    }

    public double getTemperature() {
        return Temperature;
    }

    public void setTemperature(double temperature) {
        Temperature = temperature;
    }

    public int getHumidity() {
        return humidity;
    }

    public void setHumidity(int humidity) {
        this.humidity = humidity;
    }

    public String getWeatherDescription() {
        return WeatherDescription;
    }

    public void setWeatherDescription(String weatherDescription) {
        WeatherDescription = weatherDescription;
    }

    @Override
    public String toString() {
        return "WeatherResponse{" +
                "CityName='" + CityName + '\'' +
                ", Temperature=" + Temperature +
                ", humidity=" + humidity +
                ", WeatherDescription='" + WeatherDescription + '\'' +
                '}';
    }
}
