package com.linkcode.olaapp;

	import java.time.LocalDate;

	public class Ride {

		    private static int counter = 1;

		    private int rideId;
		    private String pickup;
		    private String drop;
		    private double distance;
		    private CabType cabType;
		    private double fare;


			private LocalDate date;

		    public Ride(String pickup, String drop, double distance, CabType cabType, double fare) {
		        this.rideId = counter++;
		        this.pickup = pickup;
		        this.drop = drop;
		        this.distance = distance;
		        this.cabType = cabType;
		        this.fare = fare;
		        this.date = LocalDate.now();
		    }

		    public void display() {
		        System.out.println("Ride ID: " + rideId);
		        System.out.println("From: " + pickup );
		        System.out.println("To: " + drop);
		        System.out.println("Distance: " + distance + " km");
		        System.out.println("Cab: " + cabType);
		        System.out.println("Fare: Rs " + fare);
		        System.out.println("Date: " + date);
		        System.out.println("----------------------------------");
		    }
		}


