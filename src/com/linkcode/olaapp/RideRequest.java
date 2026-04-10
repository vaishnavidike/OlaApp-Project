package com.linkcode.olaapp;

public class RideRequest {
	
	    private String pickup;
	    private String drop;
	    private double distance;
	    private CabType cabType;

	    public RideRequest(String pickup, String drop, double distance, CabType type, String string) {
	        this.pickup = pickup;
	        this.drop = drop;
	        this.distance = distance;
	        this.cabType = type;
	    }

	    public void display() {
	        System.out.println("Pickup: " + pickup);
	        System.out.println("Drop: " + drop);
	        System.out.println("Distance: " + distance);
	        System.out.println("Cab: " + cabType);
	        System.out.println("----------------------");
	    }

		
			private int otp;

			public void setOtp(int otp) {
			    this.otp = otp;
			}

			public int getOtp() {
			    return otp;
			}
			
		}
	

