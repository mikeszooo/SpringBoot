package com.example.meteo.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;

import java.util.Date;

@Entity
@Table(name = "meteo")
public class Meteo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Temporal(TemporalType.DATE)
    private Date date;

    private Double temperature;

    private Double humidity;

    @ManyToOne
    @JoinColumn(name = "location_id")
    @JsonIgnoreProperties("meteoList")
    private Location location;

    public Meteo() {
    }

    public Meteo(Date date, Double temperature, Double humidity, Location location) {
        this.date = date;
        this.temperature = temperature;
        this.humidity = humidity;
        this.location = location;
    }

    public Long getId() {
        return id;
    }

    public Date getDate() {
        return date;
    }

    public void setDate(Date date) {
        this.date = date;
    }

    public Double getTemperature() {
        return temperature;
    }

    public void setTemperature(Double temperature) {
        this.temperature = temperature;
    }

    public Double getHumidity() {
        return humidity;
    }

    public void setHumidity(Double humidity) {
        this.humidity = humidity;
    }

    public Location getLocation() {
        return location;
    }

    public void setLocation(Location location) {
        this.location = location;
    }
}
