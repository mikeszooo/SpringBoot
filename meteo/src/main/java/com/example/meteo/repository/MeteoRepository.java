package com.example.meteo.repository;

import com.example.meteo.domain.Location;
import com.example.meteo.domain.Meteo;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;
import org.springframework.format.annotation.DateTimeFormat;

import java.util.Date;

@RepositoryRestResource(path = "meteo", collectionResourceRel = "meteo")
public interface MeteoRepository extends JpaRepository<Meteo, Long> {

    // nowsze od podanej daty ORAZ dla danej lokalizacji, wyniki stronicowane
    Page<Meteo> findByDateGreaterThanEqualAndLocation(
            @DateTimeFormat(pattern = "yyyy-MM-dd") Date date,
            Location location,
            Pageable pageable
    );
}
