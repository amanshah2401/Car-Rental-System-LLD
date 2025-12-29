package com.systemdesign.Car.Rental.System.domain.entity;

import java.util.ArrayList;
import java.util.List;

public class Customer extends Account {
    String licenseNumber;
    List<VehicleReservation> reservations = new ArrayList<>();
}

