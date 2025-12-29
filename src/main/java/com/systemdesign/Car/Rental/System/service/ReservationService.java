package com.systemdesign.Car.Rental.System.service;

import com.systemdesign.Car.Rental.System.domain.entity.VehicleReservation;
import com.systemdesign.Car.Rental.System.domain.enums.PaymentStatus;
import com.systemdesign.Car.Rental.System.domain.enums.ReservationStatus;
import com.systemdesign.Car.Rental.System.domain.payment.Payment;

public class ReservationService {

    PaymentService paymentService;
    NotificationService notificationService;

    public ReservationService(PaymentService p, NotificationService n) {
        paymentService = p;
        notificationService = n;
    }

    public boolean confirmReservation(VehicleReservation r) {
        if (!r.confirm()) return false;
        notificationService.notify(r.customer, "Reservation confirmed");
        return true;
    }

    public boolean makePayment(VehicleReservation r, Payment p) {
        if (!paymentService.collectPayment(r, p)) return false;
        r.status = ReservationStatus.ACTIVE;
        notificationService.notify(r.customer, "Payment successful");
        return true;
    }

    public void cancelReservation(VehicleReservation r) {
        r.cancel();
        if (r.payment != null) {
            r.payment.status = PaymentStatus.REFUNDED;
        }
        notificationService.notify(r.customer, "Reservation cancelled");
    }
}

