package com.example.SpringJPA.model;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "locations")
public class Location {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String countryCode;
    private double latitude;
    private double longitude;

    @OneToMany(mappedBy = "location",
            cascade = CascadeType.ALL,
            orphanRemoval = true)
    private List<WeatherData> weatherData = new ArrayList<>();

    protected Location() {}

    public Location(String name, String countryCode, double latitude, double longitude) {
        this.name = name;
        this.countryCode = countryCode;
        this.latitude = latitude;
        this.longitude = longitude;
    }

    public void addWeatherData(WeatherData data) {
        weatherData.add(data);
        data.setLocation(this);
    }

    public void removeWeatherData(WeatherData data) {
        weatherData.remove(data);
        data.setLocation(null);
    }

    //Gettery


    public List<WeatherData> getWeatherData() {
        return weatherData;
    }

    public Long getId(){
        return id;
    }

    public String getName(){
        return name;
    }

    public String getCountryCode() {
        return countryCode;
    }

    public double getLatitude(){
        return latitude;
    }

    public double getLongitude(){
        return longitude;
    }

    //Settery
    public void setName(String newName){
        this.name=newName;
    }

    public void setCountryCode(String countryCode) {
        this.countryCode = countryCode;
    }

    public void setLatitude(double newLatitude){
        this.latitude=newLatitude;
    }

    public void setLongitude(double newLongitude){
        this.longitude=newLongitude;
    }
}
