package com.linkcode.olaapp;

import java.util.Scanner;

public class MainApp {

    static Scanner sc = new Scanner(System.in);
    static UserService userService = new UserService();
    static DriverService driverService = new DriverService();
    static RideService rideService = new RideService(driverService);

    public static void main(String[] args) {

        while (true) {
            System.out.println("---------- OLA APP ----------");
            System.out.println("1. Customer");
            System.out.println("2. Driver");
            System.out.println("3. Exit");

            int choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1 -> customerMenu();
                case 2 -> driverMenu();
                case 3 -> {
                    System.out.println("Thank you!");
                    return;
                }
                default -> System.out.println("Invalid choice");
            }
        }
    }

    // ================= CUSTOMER MODULE =================

    private static void customerMenu() {
        while (true) {
            System.out.println("----------- CUSTOMER ----------");
            System.out.println("1. Sign Up");
            System.out.println("2. Login");
            System.out.println("3. Back");

            int choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1 -> signUp();
                case 2 -> {
                    if (userService.getLoggedInUser() != null) {
                        System.out.println("Already logged in!");
                        userMenu();   
                    } else {
                        login();
                    }
                }
                case 3 -> { return; }
                default -> System.out.println("Invalid choice");
            }
        }
    }

    private static void signUp() {
        System.out.println("Enter Name:");
        String name = sc.nextLine();

        System.out.println("Enter Mobile:");
        String mobile = sc.nextLine();

        System.out.println("Enter Email:");
        String email = sc.nextLine();

        System.out.println("Enter Password:");
        String password = sc.nextLine();

        userService.signUp(name, mobile, email, password);
    }

    private static void login() {
        System.out.println("Enter Email:");
        String email = sc.nextLine();

        System.out.println("Enter Password:");
        String password = sc.nextLine();

        if (userService.getLoggedInUser() != null || userService.login(email, password)) {
            userMenu();
        }
    }

    private static void userMenu() {
        while (true) {
            System.out.println("---------- USER MENU ----------");
            System.out.println("1. Book Ride");
            System.out.println("2. View Ride History");
            System.out.println("3. Complete Ride (Enter OTP)");
            System.out.println("4. Logout");

            int choice = Integer.parseInt(sc.nextLine());

            switch (choice) {

            case 1 -> {
                bookRide();
                return;   
            }
            case 2 -> rideService.showHistory(userService.getLoggedInUser());
            case 3 -> completeRide();   
            case 4 -> {
                userService.logout();
                return;
            }
                default -> System.out.println("Invalid choice");
            }
        }
    }

    

	private static void bookRide() {
        User user = userService.getLoggedInUser();
        if (user == null) {
            System.out.println("Please login first!");
            return;
        }

        try {
            System.out.println("Enter Pickup Location:");
            String pickup = sc.nextLine();

            System.out.println("Enter Drop Location:");
            String drop = sc.nextLine();

            System.out.println("Enter Distance (km):");
            double distance = Double.parseDouble(sc.nextLine());

            System.out.println("Select Cab Type:");
            System.out.println("1. MICRO (Rs10/km)");
            System.out.println("2. MINI (Rs15/km)");
            System.out.println("3. PRIME (Rs20/km)");

            int typeChoice = Integer.parseInt(sc.nextLine());

            CabType type = switch (typeChoice) {
                case 1 -> CabType.MICRO;
                case 2 -> CabType.MINI;
                case 3 -> CabType.PRIME;
                default -> throw new IllegalArgumentException("Invalid cab type");
            };

            System.out.println("Confirm booking? (yes/no)");
            String confirm = sc.nextLine();

            
            rideService.bookRide(user, pickup, drop, distance, type, confirm);

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
	private static void completeRide() {

	    User user = userService.getLoggedInUser();

	    if (user == null) {
	        System.out.println("Please login first!");
	        return;
	    }

	    System.out.println("Enter OTP:");
	    int enteredOtp = Integer.parseInt(sc.nextLine());

	    boolean result = driverService.verifyOtp(enteredOtp, user.getEmail());

	    if (result) {
	        System.out.println("Ride Completed Successfully!");

	        // 👉 EMAIL SEND
	        EmailService.sendEmail(
	            user.getEmail(),
	            "Ride Completed",
	            "Your ride has been completed successfully. Thank you for choosing us!"
	        );

	    } else {
	        System.out.println("Invalid OTP!");
	    }
	}

    // ================= DRIVER MODULE =================

    private static void driverMenu() {

        driverService.autoLogin();

        while (true) {
            System.out.println("---------- DRIVER MENU ----------");
            System.out.println("1. View Requests");
            System.out.println("2. Accept Ride");
            System.out.println("3. Back");

            int choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1 -> driverService.viewRequests();
                case 2 -> driverService.acceptRide();
                case 3 -> { return; }
                default -> System.out.println("Invalid choice");
            }
        }
    }
}