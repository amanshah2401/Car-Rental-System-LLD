package com.systemdesign.Car.Rental.System.search;

import com.systemdesign.Car.Rental.System.domain.entity.Vehicle;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

class VehicleCatalog implements Search {
    Map<String, List<Vehicle>> vehicleModels = new HashMap<>();

    @Override
    public List<Vehicle> searchByType(String type) {
        return vehicleModels.getOrDefault(type, List.of());
    }
    @Override
    public List<Vehicle> searchByModel(String model) {
        return vehicleModels.getOrDefault(model, List.of());
    }
}

