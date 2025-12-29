package com.systemdesign.Car.Rental.System.domain.entity;

import java.util.Date;
import java.util.List;

class Receptionist extends Account {
    Date dateJoined;

    List<Customer> searchCustomer(List<Customer> customers, String email) {
        return customers.stream()
                .filter(c -> c.getEmail().equals(email))
                .toList();
    }
}

