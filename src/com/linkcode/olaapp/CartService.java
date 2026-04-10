package com.linkcode.olaapp;
	import java.util.*;

	public class CartService {
	    private List<RideRequest> cart = new ArrayList<>();

	    public void addToCart(RideRequest req) {
	        cart.add(req);
	    }

	    public void viewCart() {
	        for (RideRequest r : cart) {
	            r.display();
	        }
	    }
	}

