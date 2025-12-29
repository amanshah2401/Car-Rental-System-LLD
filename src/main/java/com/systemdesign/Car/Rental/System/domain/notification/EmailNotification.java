package com.systemdesign.Car.Rental.System.domain.notification;

import com.systemdesign.Car.Rental.System.domain.entity.Account;

class EmailNotification extends Notification {
    void sendNotification(Account acc) {
        System.out.println("Email to " + acc.getEmail());
    }
}
