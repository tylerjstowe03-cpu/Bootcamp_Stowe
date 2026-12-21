package com.example.dealershipApiApp.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Entity
@Table(name = "vehicles")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Vehicle {
    @Id
    @Positive(message = "VIN has to be a positive number")
    private int vin;

    @NotBlank(message = "Make is required")
    private String make;

    @Min(value = 1974, message = "Insert a valid model year")
    private int year;

    @NotBlank(message = "Vehicle type is required")
    @Column(name = "vehicle_type")
    private String vehicleType;

    @NotBlank(message = "Model is required")
    private String model;

    @Min(value = 0, message = "Mileage cannot be negative")
    private int odometer;

    @NotBlank(message = "Color is required")
    private String color;

    @NotNull(message = "Price is needed")
    @DecimalMin(value = "0.0", message = "Price cannot be negative")
    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal price;


}
