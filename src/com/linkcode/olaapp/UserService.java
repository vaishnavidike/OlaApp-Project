package com.linkcode.olaapp;

	import java.util.HashMap;
	import java.util.Map;

	public class UserService {
		private Map<String, User> users = new HashMap<>();
	    private User loggedInUser = null;

	    public void signUp(String name, String mobile, String email, String password) {
	        if (users.containsKey(email)) {
	            System.out.println("User already exists!");
	            return;
	        }

	        users.put(email, new User(name, mobile, email, password));
	        System.out.println("Signup successful!");
	    }

	    public boolean login(String email, String password) {
	    	if (loggedInUser != null) {
	            System.out.println("Already logged in!");
	            return false;
	        }

	        User user = users.get(email);

	        if (user != null && user.getPassword().equals(password)) {
	            loggedInUser = user;
	            System.out.println("Login successful!");
	            return true;
	        }

	        System.out.println("Invalid credentials!");
	        return false;
	    }

	    public void logout() {
	        loggedInUser = null;
	        System.out.println("Logged out successfully!");
	    }

	    public User getLoggedInUser() {
	        return loggedInUser;
	    }
	}





