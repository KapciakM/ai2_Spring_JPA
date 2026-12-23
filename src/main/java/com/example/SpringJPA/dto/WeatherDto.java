package com.example.SpringJPA.dto;

import java.time.LocalDateTime;

public record WeatherDto(Long id, String name, double temperature, double humidity, LocalDateTime measuredAt) {}