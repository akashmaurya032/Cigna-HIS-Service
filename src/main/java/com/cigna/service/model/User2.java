package com.cigna.service.model;

import com.cigna.service.entity.Claim;

public class User2 {

	long clid;
	long pid;
	long hid;
	
	
	public User2() {
		super();
	}


	public User2(long pid, long hid, long clid) {
		super();
		this.pid = pid;
		this.hid = hid;
		this.clid = clid;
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


	public long getClid() {
		return clid;
	}


	public void setClid(long clid) {
		this.clid = clid;
	}


	@Override
	public String toString() {
		return "User [pid=" + pid + ", hid=" + hid + "]";
	}
	
	
	
	
}
