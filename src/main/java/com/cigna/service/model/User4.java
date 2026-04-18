package com.cigna.service.model;

import com.cigna.service.entity.Claim;
import com.cigna.service.entity.Renewal;

public class User4 {

	Renewal renewal;
	long pid;
	
	
	public User4() {
		super();
	}


	public User4(long pid, long hid, Renewal renewal) {
		super();
		this.pid = pid;
		this.renewal = renewal;
	}


	public long getPid() {
		return pid;
	}


	public void setPid(long pid) {
		this.pid = pid;
	}


	public Renewal getRenewal() {
		return renewal;
	}


	public void setRenewal(Renewal renewal) {
		this.renewal = renewal;
	}


	@Override
	public String toString() {
		return "User [pid=" + pid + "]";
	}
	
	
	
	
}
