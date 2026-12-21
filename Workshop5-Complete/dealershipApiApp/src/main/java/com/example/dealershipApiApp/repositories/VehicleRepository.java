package com.example.dealershipApiApp.repositories;

import com.example.dealershipApiApp.entities.Vehicle;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.math.BigDecimal;
import java.util.List;

@Repository
public interface VehicleRepository extends JpaRepository<Vehicle, Integer> {
    @Query("""
            SELECT v FROM Vehicle v
            WHERE (:minPrice IS NULL OR v.price >= :minPrice)
            AND (:maxPrice IS NULL OR v.price <= :maxPrice)
            AND (:make IS NULL OR LOWER(v.make) = LOWER(:make))
            AND (:model IS NULL OR LOWER(v.model) = LOWER(:model))
            AND (:minYear IS NULL OR v.year >= :minYear)
            AND (:maxYear IS NULL OR v.year <= :maxYear)
            AND (:color IS NULL OR LOWER(v.color) = LOWER(:color))
            AND (:minMiles IS NULL OR v.odometer >= :minMiles)
            AND (:maxMiles IS NULL OR v.odometer <= :maxMiles)
            AND (:type IS NULL OR LOWER(v.vehicleType) = LOWER(:type))
            """)
    List<Vehicle> searchVehicles(
            @Param("minPrice") BigDecimal minPrice,
            @Param("maxPrice") BigDecimal maxPrice,
            @Param("make") String make,
            @Param("model") String model,
            @Param("minYear") Integer minYear,
            @Param("maxYear") Integer maxYear,
            @Param("color") String color,
            @Param("minMiles") Integer minMiles,
            @Param("maxMiles") Integer maxMiles,
            @Param("type") String type);
}