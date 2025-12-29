package com.systemdesign.Car.Rental.System.domain.entity;

import com.systemdesign.Car.Rental.System.domain.enums.VehicleLogType;
import com.systemdesign.Car.Rental.System.domain.enums.VehicleStatus;
import com.systemdesign.Car.Rental.System.domain.model.VehicleLog;

import java.util.ArrayList;
import java.util.List;

public abstract class Vehicle {
    String vehicleId;
    String licensePlate;
    int passengerCapacity;
    String model;
    int manufacturingYear;
    public VehicleStatus status;

    List<VehicleLog> logs = new ArrayList<>();
    private final Object lock = new Object();

    boolean reserveVehicle() {
        synchronized (lock) {
            if (status != VehicleStatus.AVAILABLE) return false;
            status = VehicleStatus.RESERVED;
            logs.add(new VehicleLog(VehicleLogType.OTHER, "Reserved"));
            return true;
        }
    }

    void returnVehicle() {
        synchronized (lock) {
            status = VehicleStatus.AVAILABLE;
            logs.add(new VehicleLog(VehicleLogType.OTHER, "Returned"));
        }
    }
}

