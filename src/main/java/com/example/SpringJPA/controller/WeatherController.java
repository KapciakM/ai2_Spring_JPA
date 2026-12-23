package com.example.SpringJPA.controller;

import com.example.SpringJPA.dto.LocationDto;
import com.example.SpringJPA.dto.WeatherDto;
import com.example.SpringJPA.model.Location;
import com.example.SpringJPA.model.WeatherData;
import com.example.SpringJPA.repository.LocationRepo;
import com.example.SpringJPA.repository.WeatherRepo;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "http://localhost:4200")
public class WeatherController {
    private static final Logger log = LoggerFactory.getLogger(WeatherController.class);

    private final LocationRepo locationRepo;
    private final WeatherRepo weatherRepo;

    public WeatherController(LocationRepo locationRepo, WeatherRepo weatherRepo) {
        this.locationRepo = locationRepo;
        this.weatherRepo = weatherRepo;
    }

    @GetMapping("/locations")
    public List<LocationDto> getLocations() {
        List<LocationDto> result = locationRepo.findAll().stream()
                .map(l -> new LocationDto(l.getId(), l.getName()))
                .toList();
        log.info("Lista lokalizacji: zwracam {} pozycji", result.size());
        return result;
    }

    @GetMapping("/locations/{id}/weather")
    public WeatherDto getWeather(@PathVariable Long id) {
        log.info("Dane pogodowe: żądanie dla lokalizacji id={}", id);
        Location location = locationRepo.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,
                        "Nie ma lokalizacji o id " + id));
        WeatherData w = weatherRepo.findFirstByLocationIdOrderByMeasuredAtDesc(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,
                        "Brak pomiarów dla lokalizacji " + id));
        log.info("Dane pogodowe: {} -> {} °C, {}%", location.getName(), w.getTemperature(), w.getHumidity());
        return new WeatherDto(location.getId(), location.getName(),
                w.getTemperature(), w.getHumidity(), w.getMeasuredAt());
    }
}