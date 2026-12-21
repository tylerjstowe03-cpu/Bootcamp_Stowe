package com.example.dealershipApiApp.services;

import com.example.dealershipApiApp.entities.Vehicle;
import com.example.dealershipApiApp.controllers.VehicleFilters;
import com.example.dealershipApiApp.repositories.VehicleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Service
public class VehicleService {
    @Autowired
    private VehicleRepository vehicleRepository;

    public List<Vehicle> getAllVehicles() { return vehicleRepository.findAll(); }

    public Optional<Vehicle> getVehicleByVin(int vin) { return vehicleRepository.findById(vin); }
    public List<Vehicle> searchVehicles(VehicleFilters filters) {
        return searchVehicles(filters.getMinPrice(), filters.getMaxPrice(), filters.getMake(), filters.getModel(), filters.getMinYear(), filters.getMaxYear(), filters.getColor(), filters.getMinMiles(), filters.getMaxMiles(), filters.getType()); }

    public List<Vehicle> searchVehicles(BigDecimal minPrice, BigDecimal maxPrice, String make, String model, Integer minYear, Integer maxYear,
                                        String color, Integer minMiles, Integer maxMiles, String type) {
        checkRange(minPrice, maxPrice, "Price");
        checkRange(minYear, maxYear, "Year");
        checkRange(minMiles, maxMiles, "Mileage");

        return vehicleRepository.searchVehicles(minPrice, maxPrice, blankToNull(make), blankToNull(model), minYear, maxYear, blankToNull(color), minMiles, maxMiles, blankToNull(type)); }

    public Vehicle create(Vehicle vehicle) {
        if (vehicleRepository.existsById(vehicle.getVin())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "VIN already exists"); }
        return vehicleRepository.save(vehicle); }

    public Vehicle update(int vin, Vehicle vehicle) {
        Optional<Vehicle> existingVehicle = vehicleRepository.findById(vin);
        if (existingVehicle.isEmpty()) {
            return null;  }
        if (vehicle.getVin() != vin) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "VIN in the request body must match VIN in the URL"); }

        Vehicle vehicleToUpdate = existingVehicle.get();
        vehicleToUpdate.setYear(vehicle.getYear());
        vehicleToUpdate.setMake(vehicle.getMake());
        vehicleToUpdate.setModel(vehicle.getModel());
        vehicleToUpdate.setVehicleType(vehicle.getVehicleType());
        vehicleToUpdate.setColor(vehicle.getColor());
        vehicleToUpdate.setOdometer(vehicle.getOdometer());
        vehicleToUpdate.setPrice(vehicle.getPrice());

        return vehicleRepository.save(vehicleToUpdate);
    }

    public boolean delete(int vin) {
        Optional<Vehicle> vehicleToDelete = vehicleRepository.findById(vin);
        if (vehicleToDelete.isEmpty()) {
            return false; }
        vehicleRepository.delete(vehicleToDelete.get());
        return true; }

    private static String blankToNull(String value) {
        return value == null || value.isBlank() ? null : value.trim();
    }

    private static <T extends Comparable<? super T>> void checkRange(T min, T max, String name) {
        if (min != null && max != null && min.compareTo(max) > 0) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    name + " minimum cannot exceed maximum"); }
    }
}
