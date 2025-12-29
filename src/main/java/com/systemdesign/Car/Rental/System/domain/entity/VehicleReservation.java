package com.systemdesign.Car.Rental.System.domain.entity;

import com.systemdesign.Car.Rental.System.domain.enums.ReservationStatus;
import com.systemdesign.Car.Rental.System.domain.equipment.Equipment;
import com.systemdesign.Car.Rental.System.domain.model.Fine;
import com.systemdesign.Car.Rental.System.domain.payment.Payment;
import com.systemdesign.Car.Rental.System.domain.serviceaddon.Service;

import java.util.ArrayList;
import java.util.List;

public class VehicleReservation {
    int reservationId;
    public Customer customer;
    public Vehicle vehicle;

    long creationDate;
    long dueDate;
    String pickupLocation;
    String returnLocation;

    public ReservationStatus status;
    List<Equipment> equipments = new ArrayList<>();
    List<Service> services = new ArrayList<>();

    public Payment payment;
    Fine fine;

    private final Object lock = new Object();

    public VehicleReservation(Customer customer, Vehicle vehicle, long dueDate, String pickup, String drop) {
    }

    public VehicleReservation() {

    }

    public boolean confirm() {
        synchronized (lock) {
            if (!vehicle.reserveVehicle()) return false;
            status = ReservationStatus.CONFIRMED;
            return true;
        }
    }

    void complete() {
        synchronized (lock) {
            vehicle.returnVehicle();
            status = ReservationStatus.COMPLETED;
        }
    }

    public boolean cancel() {
        synchronized (lock) {
            if (status == ReservationStatus.COMPLETED) return false;
            vehicle.returnVehicle();
            status = ReservationStatus.CANCELLED;
            return true;
        }
    }
}

