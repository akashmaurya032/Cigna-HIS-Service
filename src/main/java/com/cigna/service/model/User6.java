package com.cigna.service.model;

public class User6 {

	double amount;
	long cid;
	
	
	public User6() {
		super();
	}


	public User6(double amount, long cid) {
		super();
		this.amount = amount;
		this.cid = cid;
	}


	public double getAmount() {
		return amount;
	}


	public void setAmount(double amount) {
		this.amount = amount;
	}


	public long getCid() {
		return cid;
	}


	public void setCid(long cid) {
		this.cid = cid;
	}


	@Override
	public String toString() {
		return "User6 [amount=" + amount + ", cid=" + cid + "]";
	}


	
	
	
	
	
}
