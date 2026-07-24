package com.java;

public class Candidate {
	private String name;
	private int votes;
	public String getName() {
		return name;
	}
	public Candidate(String name) {
	    this.name = name;
	    this.votes = 0;
	}
	
	public int getVotes() {
		return votes;
	}
	public void increaseVote() {
	    votes++;
	}

}
