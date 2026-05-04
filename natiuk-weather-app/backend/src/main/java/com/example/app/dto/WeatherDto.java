package com.example.app.dto;

import java.util.Date;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@NoArgsConstructor
@AllArgsConstructor
public class WeatherDto {

    private String description;
    private double feelsLike;
    private double temperature;
    private int humidity;
    private double precipitation;
    private Date sunrise;
    private Date sunset;

}
