package com.cigna.service.model;

import com.cigna.service.entity.Claim;

public class User1 {

	Claim claim;
	long pid;
	long hid;
	
	
	public User1() {
		super();
	}


	public User1(long pid, long hid, Claim claim) {
		super();
		this.pid = pid;
		this.hid = hid;
		this.claim = claim;
	}


	public long getPid() {
		return pid;
	}


	public void setPid(long pid) {
		this.pid = pid;
	}


	public long getHid() {
		return hid;
	}


	public void setHid(long hid) {
		this.hid = hid;
	}


	public Claim getClaim() {
		return claim;
	}


	public void setClaim(Claim claim) {
		this.claim = claim;
	}


	@Override
	public String toString() {
		return "User [pid=" + pid + ", hid=" + hid + "]";
	}
	
	
	
	
}
