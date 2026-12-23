package com.example.SpringJPA.repository;

import com.example.SpringJPA.model.Location;
import com.example.SpringJPA.model.WeatherData;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

import java.time.LocalDateTime;

@RepositoryRestResource
public interface WeatherRepo extends JpaRepository<WeatherData, Long> {
    Optional<WeatherData> findFirstByLocationIdOrderByMeasuredAtDesc(Long locationId);
    Page<WeatherData> findByMeasuredAtAfterAndLocation(
            LocalDateTime date,
            Location location,
            Pageable pageable
    );
}
