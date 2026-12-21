package com.example.dealershipApiApp.controllers;

import com.example.dealershipApiApp.entities.Vehicle;
import com.example.dealershipApiApp.repositories.VehicleRepository;
import com.example.dealershipApiApp.services.VehicleService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/vehicles")
public class VehicleController {
    @Autowired
    private VehicleRepository vehicleRepository;
    @Autowired
    private VehicleService vehicleService;

    @GetMapping
    public ResponseEntity<List<Vehicle>> getAllVehicles(@ModelAttribute VehicleFilters filters) {
        List<Vehicle> vehicles;

        if (filters.isEmpty()) {
            vehicles = vehicleRepository.findAll();
        } else {
            vehicles = vehicleService.searchVehicles(filters); }
        return new ResponseEntity<>(vehicles, HttpStatus.OK); }

    @GetMapping("/{vin}")
    public ResponseEntity<Vehicle> getVehicleByVin(@PathVariable int vin) {
        Optional<Vehicle> vehicle = vehicleRepository.findById(vin);

        if (vehicle.isPresent()) {
            return new ResponseEntity<>(vehicle.get(), HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND); }
    }

    @DeleteMapping("/{vin}")
    public ResponseEntity<Void> deleteVehicle(@PathVariable int vin) {
        boolean deleteSuccessful = vehicleService.delete(vin);

        if (deleteSuccessful) {
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND); }
    }

    @PostMapping
    public ResponseEntity<Vehicle> createVehicle(@RequestBody @Valid Vehicle newVehicle) {
        Vehicle vehicle = vehicleService.create(newVehicle);
        return new ResponseEntity<>(vehicle, HttpStatus.CREATED); }

    @PutMapping("/{vin}")
    public ResponseEntity<Vehicle> updateVehicle(@RequestBody @Valid Vehicle updatedFields, @PathVariable int vin) {
        Vehicle updatedVehicle = vehicleService.update(vin, updatedFields);

        if (updatedVehicle == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        } else {
            return new ResponseEntity<>(updatedVehicle, HttpStatus.OK); }
    }
}