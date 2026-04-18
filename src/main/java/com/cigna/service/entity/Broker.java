package com.cigna.service.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "broker")
public class Broker {

	@Id
	@Column(name = "bid")
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long bid;
	@Column(name = "name")
	private String name;
	@Column(name = "company")
	private String company;
	@Column(name = "contactDetails")
	private String contactDetails;
	
	
	public Broker() {
		super();
	}


	public Broker(String name, String company, String contactDetails) {
		super();
		this.name = name;
		this.company = company;
		this.contactDetails = contactDetails;
	}


	public Broker(long bid, String name, String company, String contactDetails) {
		super();
		this.bid = bid;
		this.name = name;
		this.company = company;
		this.contactDetails = contactDetails;
	}


	public long getBid() {
		return bid;
	}


	public void setBid(long bid) {
		this.bid = bid;
	}


	public String getName() {
		return name;
	}


	public void setName(String name) {
		this.name = name;
	}


	public String getCompany() {
		return company;
	}


	public void setCompany(String company) {
		this.company = company;
	}


	public String getContactDetails() {
		return contactDetails;
	}


	public void setContactDetails(String contactDetails) {
		this.contactDetails = contactDetails;
	}


	@Override
	public String toString() {
		return "Broker [bid=" + bid + ", name=" + name + ", company=" + company + ", contactDetails=" + contactDetails
				+ "]";
	}
	
	
}
