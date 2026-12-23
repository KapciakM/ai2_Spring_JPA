package com.example.SpringJPA.config;

import com.example.SpringJPA.model.Location;
import com.example.SpringJPA.model.WeatherData;
import com.example.SpringJPA.repository.LocationRepo;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class DataLoader implements CommandLineRunner {
    private final LocationRepo locationRepo;

    public DataLoader(LocationRepo locationRepo) {
        this.locationRepo = locationRepo;
    }

    @Override
    public void run(String... args) {
        if (locationRepo.count() > 0) return;
        add("Szczecin", 53.43, 14.55, 18.0, 72);
        add("Warszawa", 52.23, 21.01, 21.0, 55);
        add("Kraków", 50.06, 19.94, 16.0, 81);
    }

    private void add(String name, double lat, double lon, double temp, double humidity) {
        Location l = new Location(name, "PL", lat, lon);
        l.addWeatherData(new WeatherData(LocalDateTime.now().minusHours(1), temp - 1, humidity));
        l.addWeatherData(new WeatherData(LocalDateTime.now(), temp, humidity));
        locationRepo.save(l);
    }
}