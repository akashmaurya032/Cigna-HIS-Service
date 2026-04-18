package com.cigna.service.entity;

import jakarta.persistence.*;

import com.fasterxml.jackson.annotation.JsonBackReference;

@Entity
@Table(name = "renewal")
public class Renewal {

	@Id
	@Column(name = "rid")
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long rid;
	@Column(name = "renewDate")
	private String renewDate;
	@Column(name = "renewAmount")
	private double renewAmount;
	
	@OneToOne
	@JoinColumn(name = "pid", referencedColumnName = "pid")
	private Policy policy;

	
	
	public Renewal() {
		super();
	}

	public Renewal(String renewDate, double renewAmount) {
		super();
		this.renewDate = renewDate;
		this.renewAmount = renewAmount;
	}



	public Renewal(long rid, String renewDate, double renewAmount, Policy policy) {
		super();
		this.rid = rid;
		this.renewDate = renewDate;
		this.renewAmount = renewAmount;
		this.policy = policy;
	}

	public long getRid() {
		return rid;
	}

	public void setRid(long rid) {
		this.rid = rid;
	}

	public String getRenewDate() {
		return renewDate;
	}

	public void setRenewDate(String renewDate) {
		this.renewDate = renewDate;
	}

	public double getRenewAmount() {
		return renewAmount;
	}

	public void setRenewAmount(double renewAmount) {
		this.renewAmount = renewAmount;
	}

	public Policy getPolicy() {
		return policy;
	}

	public void setPolicy(Policy policy) {
		this.policy = policy;
	}

	@Override
	public String toString() {
		return "Renewal [rid=" + rid + ", renewDate=" + renewDate + ", renewAmount=" + renewAmount + "]";
	}
	
	
	
}
