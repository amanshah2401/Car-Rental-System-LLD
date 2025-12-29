package com.systemdesign.Car.Rental.System.service;

import com.systemdesign.Car.Rental.System.domain.entity.VehicleReservation;
import com.systemdesign.Car.Rental.System.domain.payment.Payment;

public class PaymentService {
    boolean collectPayment(VehicleReservation r, Payment p) {
        if (p.makePayment()) {
            r.payment = p;
            return true;
        }
        return false;
    }
}

