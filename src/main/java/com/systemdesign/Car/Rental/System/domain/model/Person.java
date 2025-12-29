package com.systemdesign.Car.Rental.System.domain.model;

public class Person {
    String name;
    Address address;
    public String email;
    String phone;
    public String getName() {
        return name;
    }

    public Address getAddress() {
        return address;
    }

    public String getEmail() {
        return email;
    }

    public String getPhone() {
        return phone;
    }
}

