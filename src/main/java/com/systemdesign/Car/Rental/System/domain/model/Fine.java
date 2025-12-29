package com.systemdesign.Car.Rental.System.domain.model;

public class Fine {
    double amount;
    String reason;

    static Fine lateReturn(long hours) {
        return new Fine(hours * 100, "Late return");
    }

    Fine(double a, String r) {
        amount = a;
        reason = r;
    }
}

