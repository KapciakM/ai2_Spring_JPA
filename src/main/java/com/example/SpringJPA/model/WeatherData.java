package com.example.SpringJPA.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "weather_data")
public class WeatherData {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDateTime measuredAt;
    private double temperature;
    private double humidity;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "location_id", nullable = false)
    private Location location;

    protected WeatherData() {}

    public WeatherData(LocalDateTime measuredAt, double temperature, double humidity) {
        this.measuredAt = measuredAt;
        this.temperature = temperature;
        this.humidity = humidity;
    }

    // Getters
    public Long getId(){
        return id;
    }

    public LocalDateTime getMeasuredAt(){
        return measuredAt;
    }

    public double getTemperature(){
        return temperature;
    }

    public double getHumidity(){
        return humidity;
    }

    public Location getLocation(){
        return location;
    }

    // Setters
    public void setMeasuredAt(LocalDateTime newMeasuredAt){
        this.measuredAt=newMeasuredAt;
    }

    public void setTemperature(double newTemperature){
        this.temperature=newTemperature;
    }

    public void setHumidity(double newHumidity){
        this.humidity=newHumidity;
    }

    public void setLocation(Location location) {
        this.location = location;
    }
}
