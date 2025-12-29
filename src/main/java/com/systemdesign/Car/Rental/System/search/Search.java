package com.systemdesign.Car.Rental.System.search;

import com.systemdesign.Car.Rental.System.domain.entity.Vehicle;

import java.util.List;

interface Search {
    List<Vehicle> searchByType(String type);
    List<Vehicle> searchByModel(String model);
}

