package com.cigna.service.entity;

import java.util.Set;

import jakarta.persistence.*;
import com.fasterxml.jackson.annotation.JsonBackReference;

@Entity
@Table(name = "healthlocker")
public class HealthLocker {

	@Id
	@Column(name = "hlid")
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long hlid;
	
	@OneToOne
	@JoinColumn(name = "cid", referencedColumnName = "cid")
	@JsonBackReference(value = "healthLocker-customer")
	private Customer customer;
	
	@OneToMany(mappedBy = "healthLocker")
	@JsonBackReference(value = "healthLocker-healthRecord")
	Set<HealthRecord> healthRecords;

	public HealthLocker() {
		super();
	}

	public HealthLocker(long hlid, Customer customer, Set<HealthRecord> healthRecords) {
		super();
		this.hlid = hlid;
		this.customer = customer;
		this.healthRecords = healthRecords;
	}

	public long getHlid() {
		return hlid;
	}

	public void setHlid(long hlid) {
		this.hlid = hlid;
	}

	public Customer getCustomer() {
		return customer;
	}

	public void setCustomer(Customer customer) {
		this.customer = customer;
	}

	public Set<HealthRecord> getHealthRecords() {
		return healthRecords;
	}

	public void setHealthRecords(Set<HealthRecord> healthRecords) {
		this.healthRecords = healthRecords;
	}

	@Override
	public String toString() {
		return "HealthLocker [hlid=" + hlid + "]";
	}
	
	
	
}
