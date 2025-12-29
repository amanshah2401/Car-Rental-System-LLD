package com.systemdesign.Car.Rental.System.domain.entity;

import com.systemdesign.Car.Rental.System.domain.model.Address;

import java.util.ArrayList;
import java.util.List;

public class CarRentalBranch {
    String name;
    Address address;
    List<ParkingStall> stalls = new ArrayList<>();
}

