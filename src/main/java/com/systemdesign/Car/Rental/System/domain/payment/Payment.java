package com.systemdesign.Car.Rental.System.domain.payment;

import com.systemdesign.Car.Rental.System.domain.enums.PaymentStatus;

public abstract class Payment {
    double amount;
    public PaymentStatus status;
    long timestamp;

    public synchronized boolean makePayment() {
        if (status == PaymentStatus.COMPLETED) return true;
        status = PaymentStatus.COMPLETED;
        timestamp = System.currentTimeMillis();
        return true;
    }
}

