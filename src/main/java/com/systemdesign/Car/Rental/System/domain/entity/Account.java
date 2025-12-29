package com.systemdesign.Car.Rental.System.domain.entity;

import com.systemdesign.Car.Rental.System.domain.enums.AccountStatus;
import com.systemdesign.Car.Rental.System.domain.model.Person;

public abstract class Account extends Person {
    String accountId;
    String password;
    AccountStatus status;

    synchronized boolean authenticate(String pwd) {
        return status == AccountStatus.ACTIVE && password.equals(pwd);
    }

    synchronized void resetPassword(String newPwd) {
        password = newPwd;
    }
}

