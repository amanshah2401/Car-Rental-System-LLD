package com.systemdesign.Car.Rental.System.facade;

import com.systemdesign.Car.Rental.System.domain.entity.CarRentalBranch;
import com.systemdesign.Car.Rental.System.domain.entity.Customer;
import com.systemdesign.Car.Rental.System.domain.entity.Vehicle;
import com.systemdesign.Car.Rental.System.domain.entity.VehicleReservation;
import com.systemdesign.Car.Rental.System.service.NotificationService;
import com.systemdesign.Car.Rental.System.service.PaymentService;
import com.systemdesign.Car.Rental.System.service.ReservationService;

import java.util.ArrayList;
import java.util.List;

public class CarRentalSystem {
    String name;
    List<CarRentalBranch> branches = new ArrayList<>();

    public ReservationService reservationService;

    public CarRentalSystem() {
        reservationService =
                new ReservationService(new PaymentService(),
                        new NotificationService());
    }
    public VehicleReservation createReservation(
            Customer customer,
            Vehicle vehicle,
            long dueDate,
            String pickup,
            String drop
    ) {
        VehicleReservation r = new VehicleReservation(customer, vehicle, dueDate, pickup, drop);
        return r;
    }

    public void confirmReservation(VehicleReservation r) {
        reservationService.confirmReservation(r);
    }
    void addNewBranch(CarRentalBranch b) {
        branches.add(b);
    }
}
