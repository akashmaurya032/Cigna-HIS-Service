package com.cigna.service.entity;

import java.util.Set;

import jakarta.persistence.*;

import com.fasterxml.jackson.annotation.JsonBackReference;

@Entity
@Table(name = "policy")
public class Policy {

	@Id
	@Column(name = "pid")
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long pid;
	@Column(name = "policyNumber")
	private String policyNumber;
	@Column(name = "type")
	private String type;
	@Column(name = "premium")
	private double premium;
	@Column(name = "active")
	private boolean active;
	
	@ManyToOne
	@JoinColumn(name = "cid", referencedColumnName = "cid")
	private Customer customer;

	@OneToMany(mappedBy = "policy")
	@JsonBackReference(value = "Policy-Claims")
	private Set<Claim> claims;
	
	@OneToOne(mappedBy = "policy")
	@JsonBackReference(value = "policy-renewal")
	private Renewal renewal;
	
	public Policy() {
		super();
	}



	public Policy(String policyNumber, String type, double premium, boolean active) {
		super();
		this.policyNumber = policyNumber;
		this.type = type;
		this.premium = premium;
		this.active = active;
	}



	public Policy(long pid, String policyNumber, String type, double premium, boolean active, Customer customer,
			Set<Claim> claims, Renewal renewal) {
		super();
		this.pid = pid;
		this.policyNumber = policyNumber;
		this.type = type;
		this.premium = premium;
		this.active = active;
		this.customer = customer;
		this.claims = claims;
		this.renewal = renewal;
	}



	public long getPid() {
		return pid;
	}



	public void setPid(long pid) {
		this.pid = pid;
	}



	public String getPolicyNumber() {
		return policyNumber;
	}



	public void setPolicyNumber(String policyNumber) {
		this.policyNumber = policyNumber;
	}



	public String getType() {
		return type;
	}



	public void setType(String type) {
		this.type = type;
	}



	public double getPremium() {
		return premium;
	}



	public void setPremium(double premium) {
		this.premium = premium;
	}



	public boolean isActive() {
		return active;
	}



	public void setActive(boolean active) {
		this.active = active;
	}



	public Customer getCustomer() {
		return customer;
	}



	public void setCustomer(Customer customer) {
		this.customer = customer;
	}



	public Set<Claim> getClaims() {
		return claims;
	}



	public void setClaims(Set<Claim> claims) {
		this.claims = claims;
	}



	public Renewal getRenewal() {
		return renewal;
	}



	public void setRenewal(Renewal renewal) {
		this.renewal = renewal;
	}



	@Override
	public String toString() {
		return "Policy [pid=" + pid + ", policyNumber=" + policyNumber + ", type=" + type + ", premium=" + premium
				+ ", active=" + active + "]";
	}



	
	
	


	
	
}
