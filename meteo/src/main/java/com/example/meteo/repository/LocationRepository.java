package com.example.meteo.repository;

import com.example.meteo.domain.Location;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

import java.util.Optional;

@RepositoryRestResource(path = "locations", collectionResourceRel = "locations")
public interface LocationRepository extends JpaRepository<Location, Long> {

    // wyszukiwanie lokalizacji wg kodu kraju, wyniki stronicowane
    Page<Location> findByCountryCode(String countryCode, Pageable pageable);

    // pojedyncza lokalizacja wg nazwy miasta
    Optional<Location> findByCityName(String cityName);
}
