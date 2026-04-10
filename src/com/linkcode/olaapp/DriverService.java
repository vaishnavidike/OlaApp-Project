package com.linkcode.olaapp;

import java.util.*;

public class DriverService {

    private List<RideRequest> requests = new ArrayList<>();
    private int currentOtp;

    public void autoLogin() {
        System.out.println("Driver logged in!");
    }

    public void addRequest(RideRequest request) {
        requests.add(request);
    }

    public void viewRequests() {
        if (requests.isEmpty()) {
            System.out.println("No requests available!");
            return;
        }

        for (RideRequest r : requests) {
            r.display();
        }
    }

    public void acceptRide() {
        if (requests.isEmpty()) {
            System.out.println("No requests!");
            return;
        }

        RideRequest req = requests.remove(0);
        System.out.println("Ride Accepted!");
        req.display();

        currentOtp = OTPService.generateOTP();
        System.out.println("OTP: " + currentOtp);
    }

    public boolean verifyOtp(int enteredOtp, String string) {
        return enteredOtp == currentOtp;
    }
}