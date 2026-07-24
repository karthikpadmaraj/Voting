package com.java;
import java.util.*;
public class Votingsystem {
	HashMap<String,User>users=new HashMap<>();
	HashMap<String,Boolean>voted=new HashMap<>();
	HashMap<String,Candidate>candidates=new HashMap<>();
	//Votingsystem system=new Votingsystem();
	public Votingsystem() {
		   candidates.put("Karthik", new Candidate("Karthik"));
		    candidates.put("Ram", new Candidate("Ram"));
		    candidates.put("Vishal", new Candidate("Vishal"));
	}
    
		    public void register(String username,String password) {
		    	if(users.containsKey(username)) {
		    		System.out.println("User alredy exist");
		    		return;
		    	}
		    	User user=new User(username,password);
		    	users.put(username,user);
		    	voted.put(username, false);
		    	System.out.println("Registered sucessfully");
		    }
		    public boolean login(String username, String password) {
		        if (!users.containsKey(username)) {
		            System.out.println("User not found.");
		            return false;
		        }
		        User user = users.get(username);
		        if (user.getPassword().equals(password)) {
		            System.out.println("Login Successful");
		            return true;
		        } else {
		            System.out.println("Invalid Password");
		            return false;
		        }
		    }
		    public void displayCandidates() {
		        System.out.println("Candidate List");
		        for (String name : candidates.keySet()) {
		            System.out.println(name);
		        }

		    }    
		    public void vote(String username, String candidateName) {
		        if (voted.get(username)) {
		            System.out.println("You have already voted.");
		            return;
		        }
		        Candidate candidate = candidates.get(candidateName);
		        if (candidate == null) {
		            System.out.println("Candidate not found.");
		            return;
		        }
		        candidate.increaseVote();
		        voted.put(username, true);
		        System.out.println("Vote Cast Successfully.");
		    }		    
		    public void result() {
		        String winner = "";
		        int max = 0;
		        System.out.println("\nElection Result");
		        for (Candidate c : candidates.values()) {
		            System.out.println(c.getName() + " : " + c.getVotes());
		            if (c.getVotes() > max) {
		                max = c.getVotes();
		                winner = c.getName();
		            }
		        }
		        System.out.println("\nWinner : " + winner);
		    }


}