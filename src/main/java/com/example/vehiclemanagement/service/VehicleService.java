
package com.example.vehiclemanagement.service;

import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import com.example.vehiclemanagement.entity.Vehicle;
import com.example.vehiclemanagement.repository.VehicleRepository;

import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Service
public class VehicleService {

    private final VehicleRepository vehicleRepository;

    // Constructor injection
    public VehicleService(VehicleRepository vehicleRepository) {
        this.vehicleRepository = vehicleRepository;
    }

    // Add a new vehicle
    public Vehicle addVehicle(Vehicle vehicle) {
        return vehicleRepository.save(vehicle);
    }

    // Get all vehicles
    public List<Vehicle> getAllVehicles() {
        return vehicleRepository.findAll();
    }

    // Search vehicles by brand
    public List<Vehicle> searchVehiclesByBrand(String brand) {
        return vehicleRepository.findByBrandContainingIgnoreCase(brand);
    }

    // Filter vehicles by fuel type
    public List<Vehicle> filterByFuelType(String fuelType) {
        return vehicleRepository.findByFuelTypeIgnoreCase(fuelType);
    }

    // Filter vehicles by price range
    public List<Vehicle> filterByPriceRange(
            BigDecimal minPrice, BigDecimal maxPrice) {
        return vehicleRepository.findByPriceBetween(minPrice, maxPrice);
    }

    // Get vehicle by ID
    public Optional<Vehicle> getVehicleById(Integer id) {
        return vehicleRepository.findById(id);
    }

    // Update vehicle
    public Vehicle updateVehicle(Integer id, Vehicle updatedVehicle) {

        Vehicle existingVehicle = vehicleRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
            HttpStatus.NOT_FOUND,
            "Vehicle not found with ID: " + id));

        existingVehicle.setBrand(updatedVehicle.getBrand());
        existingVehicle.setModel(updatedVehicle.getModel());
        existingVehicle.setVehicleType(updatedVehicle.getVehicleType());
        existingVehicle.setFuelType(updatedVehicle.getFuelType());
        existingVehicle.setManufacturingYear(updatedVehicle.getManufacturingYear());
        existingVehicle.setPrice(updatedVehicle.getPrice());
        existingVehicle.setRegistrationNumber(updatedVehicle.getRegistrationNumber());

        return vehicleRepository.save(existingVehicle);
    }

    // Delete vehicle
    public void deleteVehicle(Integer id) {

        Vehicle vehicle = vehicleRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
             HttpStatus.NOT_FOUND,
            "Vehicle not found with ID: " + id));

        vehicleRepository.delete(vehicle);
    }
}
