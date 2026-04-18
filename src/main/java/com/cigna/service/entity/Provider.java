package com.cigna.service.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "provider")
public class Provider {

	@Id
	@Column(name = "pid")
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long pid;
	@Column(name = "name")
	private String name;
	@Column(name = "facility")
	private String facility;
	@Column(name = "address")
	private String address;
	@Column(name = "phone")
	private long phone;
	
	public Provider() {
		super();
	}

	public Provider(String name, String facility, String address, long phone) {
		super();
		this.name = name;
		this.facility = facility;
		this.address = address;
		this.phone = phone;
	}

	public Provider(long pid, String name, String facility, String address, long phone) {
		super();
		this.pid = pid;
		this.name = name;
		this.facility = facility;
		this.address = address;
		this.phone = phone;
	}

	public long getPid() {
		return pid;
	}

	public void setPid(long pid) {
		this.pid = pid;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getFacility() {
		return facility;
	}

	public void setFacility(String facility) {
		this.facility = facility;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public long getPhone() {
		return phone;
	}

	public void setPhone(long phone) {
		this.phone = phone;
	}

	@Override
	public String toString() {
		return "Provider [pid=" + pid + ", name=" + name + ", facility=" + facility + ", address=" + address
				+ ", phone=" + phone + "]";
	}
	
	
}
