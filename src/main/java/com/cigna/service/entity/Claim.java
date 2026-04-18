package com.cigna.service.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

import com.fasterxml.jackson.annotation.JsonBackReference;

@Entity
@Table(name = "claim")
public class Claim {

	@Id
	@Column(name = "cid")
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long cid;
	@Column(name = "claimAmount")
	private double claimAmount;
	@Column(name = "claimDate")
	private String claimDate;
	@Column(name = "status")
	private String status;
	
	@ManyToOne
	@JoinColumn(name = "pid", referencedColumnName = "pid")
	private Policy policy;
	
	@ManyToOne
	@JoinColumn(name = "hid", referencedColumnName = "hid")
	private Hospital hospital;

	
	public Claim() {
		super();
	}


	public Claim(double claimAmount, String claimDate, String status) {
		super();
		this.claimAmount = claimAmount;
		this.claimDate = claimDate;
		this.status = status;
	}


	public Claim(long cid, double claimAmount, String claimDate, String status, Policy policy, Hospital hospital) {
		super();
		this.cid = cid;
		this.claimAmount = claimAmount;
		this.claimDate = claimDate;
		this.status = status;
		this.policy = policy;
		this.hospital = hospital;
	}


	public long getCid() {
		return cid;
	}


	public void setCid(long cid) {
		this.cid = cid;
	}


	public double getClaimAmount() {
		return claimAmount;
	}


	public void setClaimAmount(double claimAmount) {
		this.claimAmount = claimAmount;
	}


	public String getClaimDate() {
		return claimDate;
	}


	public void setClaimDate(String claimDate) {
		this.claimDate = claimDate;
	}


	public String getStatus() {
		return status;
	}


	public void setStatus(String status) {
		this.status = status;
	}


	public Policy getPolicy() {
		return policy;
	}


	public void setPolicy(Policy policy) {
		this.policy = policy;
	}


	public Hospital getHospital() {
		return hospital;
	}


	public void setHospital(Hospital hospital) {
		this.hospital = hospital;
	}


	@Override
	public String toString() {
		return "Claim [cid=" + cid + ", claimAmount=" + claimAmount + ", claimDate=" + claimDate + ", status=" + status
				+ "]";
	}
	
	
	
}
