package com.systemdesign.Car.Rental.System.domain.model;

public final class Address {
    final String street, city, state, zip, country;
    public Address(String s, String c, String st, String z, String co) {
        street = s; city = c; state = st; zip = z; country = co;
    }
}

