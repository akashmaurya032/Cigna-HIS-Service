package com.cigna.service.model;

import com.cigna.service.entity.HealthLocker;

public class User5 {

	HealthLocker hl;
	long cid;
	
	
	public User5() {
		super();
	}

	public User5(HealthLocker hl, long cid) {
		super();
		this.hl = hl;
		this.cid = cid;
	}



	public HealthLocker getHl() {
		return hl;
	}

	public void setHl(HealthLocker hl) {
		this.hl = hl;
	}

	public long getCid() {
		return cid;
	}

	public void setCid(long cid) {
		this.cid = cid;
	}

	@Override
	public String toString() {
		return "User5 [cid=" + cid + "]";
	}
	
	
	
	
}
