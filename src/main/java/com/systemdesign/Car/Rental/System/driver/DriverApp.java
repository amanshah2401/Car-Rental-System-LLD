package com.systemdesign.Car.Rental.System.driver;

import com.systemdesign.Car.Rental.System.domain.entity.Car;
import com.systemdesign.Car.Rental.System.domain.entity.Customer;
import com.systemdesign.Car.Rental.System.domain.entity.Vehicle;
import com.systemdesign.Car.Rental.System.domain.entity.VehicleReservation;
import com.systemdesign.Car.Rental.System.domain.enums.VehicleStatus;
import com.systemdesign.Car.Rental.System.domain.model.Address;
import com.systemdesign.Car.Rental.System.domain.payment.CreditCard;
import com.systemdesign.Car.Rental.System.facade.CarRentalSystem;

public class DriverApp {
    public void run() {

        Address addr = new Address("Street","City","State","Zip","Country");

        Customer customer = new Customer();
        customer.email = "aman@mail.com";

        Vehicle car = new Car();
        car.status = VehicleStatus.AVAILABLE;

        VehicleReservation r = new VehicleReservation();
        r.customer = customer;
        r.vehicle = car;

        CarRentalSystem system = new CarRentalSystem();

        system.reservationService.confirmReservation(r);
        system.reservationService.makePayment(r, new CreditCard());
        system.reservationService.cancelReservation(r);
    }
}

