package com.linkcode.olaapp;

	import java.util.Random;

	public class OTPService {
	    public static int generateOTP() {
	        Random r = new Random();
	        return 1000 + r.nextInt(9000);
	    }
	}


