package org.parkinglot;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SmartParkingSystemApplication {
    public static void main(String[] args) {
        SpringApplication.run(SmartParkingSystemApplication.class, args);
        System.out.println("🚗 Smart Parking System is running on http://localhost:8080");

    }
}
