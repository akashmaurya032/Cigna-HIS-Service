package com.cigna.service.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "feeschedule")
public class FeeSchecule {

	@Id
	@Column(name = "fid")
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long fid;
	@Column(name = "code")
	private String code;
	@Column(name = "description")
	private String description;
	@Column(name = "amount")
	private double amount;
	
	public FeeSchecule() {
		super();
	}

	public FeeSchecule(String code, String description, double amount) {
		super();
		this.code = code;
		this.description = description;
		this.amount = amount;
	}

	public FeeSchecule(long fid, String code, String description, double amount) {
		super();
		this.fid = fid;
		this.code = code;
		this.description = description;
		this.amount = amount;
	}

	public long getFid() {
		return fid;
	}

	public void setFid(long fid) {
		this.fid = fid;
	}

	public String getCode() {
		return code;
	}

	public void setCode(String code) {
		this.code = code;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public double getAmount() {
		return amount;
	}

	public void setAmount(double amount) {
		this.amount = amount;
	}

	@Override
	public String toString() {
		return "FeeSchecule [fid=" + fid + ", code=" + code + ", description=" + description + ", amount=" + amount
				+ "]";
	}
	
	
}
