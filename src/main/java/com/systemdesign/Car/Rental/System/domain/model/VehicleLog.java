package com.systemdesign.Car.Rental.System.domain.model;

import com.systemdesign.Car.Rental.System.domain.enums.VehicleLogType;

public class VehicleLog {
    VehicleLogType logType;
    String description;
    long creationDate;

    public VehicleLog(VehicleLogType t, String d) {
        logType = t;
        description = d;
        creationDate = System.currentTimeMillis();
    }
}

