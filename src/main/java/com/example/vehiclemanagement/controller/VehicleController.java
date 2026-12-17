
package com.example.vehiclemanagement.controller;

import com.example.vehiclemanagement.entity.Vehicle;
import com.example.vehiclemanagement.service.VehicleService;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.math.BigDecimal;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/vehicles")
public class VehicleController {

    private final VehicleService vehicleService;

    // Constructor injection
    public VehicleController(VehicleService vehicleService) {
        this.vehicleService = vehicleService;
    }

    // Add a new vehicle with validation
    @PostMapping
    public Vehicle addVehicle(@Valid @RequestBody Vehicle vehicle) {
        return vehicleService.addVehicle(vehicle);
    }

    // Get all vehicles
    @GetMapping
    public List<Vehicle> getAllVehicles() {
        return vehicleService.getAllVehicles();
    }
    // Search vehicles by brand
    @GetMapping("/search")
    public List<Vehicle> searchVehiclesByBrand(@RequestParam String brand) {
        return vehicleService.searchVehiclesByBrand(brand);
    }

    // Filter vehicles by fuel type
    @GetMapping("/fuel")
    public List<Vehicle> filterByFuelType(@RequestParam String fuelType) {
        return vehicleService.filterByFuelType(fuelType);
    }

    // Filter vehicles by price range
    @GetMapping("/price")
    public List<Vehicle> filterByPriceRange(
            @RequestParam BigDecimal minPrice,
            @RequestParam BigDecimal maxPrice) {

        return vehicleService.filterByPriceRange(minPrice, maxPrice);
    }



    // Get vehicle by ID
    @GetMapping("/{id}")
    public ResponseEntity<Vehicle> getVehicleById(@PathVariable Integer id) {
        return vehicleService.getVehicleById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Update vehicle
    @PutMapping("/{id}")
    public Vehicle updateVehicle(
            @PathVariable Integer id,
            @RequestBody Vehicle vehicle) {
        return vehicleService.updateVehicle(id, vehicle);
    }

    // Delete vehicle
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteVehicle(@PathVariable Integer id) {
        vehicleService.deleteVehicle(id);
        return ResponseEntity.ok("Vehicle deleted successfully");
    }
}
