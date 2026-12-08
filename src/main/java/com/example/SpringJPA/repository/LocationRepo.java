package com.example.SpringJPA.repository;

import com.example.SpringJPA.model.Location;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;
import java.util.Optional;

@RepositoryRestResource
public interface LocationRepo extends JpaRepository<Location, Long> {
    Page<Location> findByCountryCode(String countryCode, Pageable pageable);

    Optional<Location> findByName(String name);
}

