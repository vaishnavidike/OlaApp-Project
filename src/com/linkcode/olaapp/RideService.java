package com.linkcode.olaapp;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class RideService {

    private Map<String, List<Ride>> rideHistory = new HashMap<>();

    
    private DriverService driverService;

    public RideService(DriverService driverService) {
        this.driverService = driverService;
    }

    public void bookRide(User user, String pickup, String drop, double distance, CabType type, String confirm) {

        double fare = distance * type.getRate();
        System.out.println("Estimated Fare: Rs " + fare);

        if (!confirm.equalsIgnoreCase("yes")) {
            System.out.println("Ride cancelled!");
            return;
        }

        
//        RideRequest request = new RideRequest(pickup, drop, distance, type);
        RideRequest request = new RideRequest(pickup, drop, distance, type, user.getEmail());

        driverService.addRequest(request);
        System.out.println("Request sent to driver...");

        Ride ride = new Ride(pickup, drop, distance, type, fare);

        rideHistory.putIfAbsent(user.getEmail(), new ArrayList<>());
        rideHistory.get(user.getEmail()).add(ride);

        System.out.println("Ride booked successfully!");
        EmailService.sendEmail(
                user.getEmail(),
                "Ride Booked",
                "Your ride from " + pickup + " to " + drop + " is booked.\nFare: Rs " + fare
            );
    }

    public void showHistory(User user) {
        List<Ride> rides = rideHistory.get(user.getEmail());

        if (rides == null || rides.isEmpty()) {
            System.out.println("No ride history!");
            return;
        }

        for (Ride r : rides) {
            r.display();
        }
    }
}