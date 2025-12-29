package com.systemdesign.Car.Rental.System.domain.notification;

import com.systemdesign.Car.Rental.System.domain.entity.Account;

abstract class Notification {
    String content;
    long createdOn;

    abstract void sendNotification(Account account);
}

