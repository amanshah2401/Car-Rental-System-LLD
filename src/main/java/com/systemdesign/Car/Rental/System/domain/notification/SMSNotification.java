package com.systemdesign.Car.Rental.System.domain.notification;

import com.systemdesign.Car.Rental.System.domain.entity.Account;

class SMSNotification extends Notification {
    void sendNotification(Account acc) {
        System.out.println("SMS to " + acc.getPhone());
    }
}
