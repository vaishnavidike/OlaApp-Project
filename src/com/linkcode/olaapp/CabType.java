package com.linkcode.olaapp;

	public enum CabType {
		
		  
			MICRO(10),
		    MINI(15),
		    PRIME(20);

		    private int ratePerKm;

		    CabType(int rate) {
		        this.ratePerKm = rate;
		    }

		    public int getRate() {
		        return ratePerKm;
		    }
		}

