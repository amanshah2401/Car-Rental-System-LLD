package com.systemdesign.Car.Rental.System;

import com.systemdesign.Car.Rental.System.driver.DriverApp;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class CarRentalSystemApplication {

	public static void main(String[] args) {

        SpringApplication.run(CarRentalSystemApplication.class, args);
        DriverApp driverApp=new DriverApp();
        driverApp.run();
	}

}
