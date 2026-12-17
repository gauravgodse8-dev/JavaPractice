
package com.example.vehiclemanagement.repository;

import com.example.vehiclemanagement.entity.Vehicle;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.math.BigDecimal;

public interface VehicleRepository extends JpaRepository<Vehicle, Integer> {
    // Search vehicles by brand
List<Vehicle> findByBrandContainingIgnoreCase(String brand);
// Filter vehicles by fuel type
List<Vehicle> findByFuelTypeIgnoreCase(String fuelType);

// Filter vehicles by price range
List<Vehicle> findByPriceBetween(BigDecimal minPrice, BigDecimal maxPrice);
}
