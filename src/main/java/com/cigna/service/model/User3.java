package com.cigna.service.model;

import com.cigna.service.entity.HealthRecord;

public class User3 {

	HealthRecord hr;
	long hlid;
	
	
	public User3() {
		super();
	}


	public User3(long hlid, HealthRecord hr) {
		super();
		this.hlid = hlid;
		this.hr = hr;
	}


	public long getHlid() {
		return hlid;
	}


	public void setHlid(long hlid) {
		this.hlid = hlid;
	}

	public HealthRecord getHr() {
		return hr;
	}


	public void setHr(HealthRecord hr) {
		this.hr = hr;
	}


	@Override
	public String toString() { 
		return "User [ hlid = " + hlid + "]";
	}
	
	
	
	
}
