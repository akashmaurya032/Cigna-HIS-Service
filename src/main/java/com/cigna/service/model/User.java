package com.cigna.service.model;

public class User {

	long pid;
	long cid;
	
	
	public User() {
		super();
	}


	public User(long pid, long cid) {
		super();
		this.pid = pid;
		this.cid = cid;
	}


	public long getPid() {
		return pid;
	}


	public void setPid(long pid) {
		this.pid = pid;
	}


	public long getCid() {
		return cid;
	}


	public void setCid(long cid) {
		this.cid = cid;
	}


	@Override
	public String toString() {
		return "User [pid=" + pid + ", cid=" + cid + "]";
	}
	
	
	
	
}
