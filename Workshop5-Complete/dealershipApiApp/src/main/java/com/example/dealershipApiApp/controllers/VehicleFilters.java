package com.example.dealershipApiApp.controllers;

import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
public class VehicleFilters {

    private BigDecimal minPrice;
    private BigDecimal maxPrice;
    private String make;
    private String model;
    private Integer minYear;
    private Integer maxYear;
    private String color;
    private Integer minMiles;
    private Integer maxMiles;
    private String type;

    public boolean isEmpty() {
        return minPrice == null && maxPrice == null
                && make == null && model == null
                && minYear == null && maxYear == null
                && color == null && minMiles == null
                && maxMiles == null && type == null; }
}
