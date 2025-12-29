package com.systemdesign.Car.Rental.System.service;

import com.systemdesign.Car.Rental.System.domain.entity.Account;

public class NotificationService {
    void notify(Account acc, String msg) {
        System.out.println("Notify: " + msg);
    }
}

