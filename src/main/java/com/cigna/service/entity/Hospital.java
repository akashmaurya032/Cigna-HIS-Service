package com.cigna.service.entity;

import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

import com.fasterxml.jackson.annotation.JsonBackReference;

@Entity
@Table(name = "hospital")
public class Hospital {

	@Id
	@Column(name = "hid")
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long hid;
	@Column(name = "name")
	private String name;
	@Column(name = "city")
	private String city;
	@Column(name = "address")
	private String address;
	
	@OneToMany(mappedBy = "hospital")
	@JsonBackReference(value = "hospital-claims")
	private List<Claim> claims;

	public Hospital() {
		super();
	}

	public Hospital(String name, String city, String address) {
		super();
		this.name = name;
		this.city = city;
		this.address = address;
	}

	public Hospital(long hid, String name, String city, String address, List<Claim> claims) {
		super();
		this.hid = hid;
		this.name = name;
		this.city = city;
		this.address = address;
		this.claims = claims;
	}

	public long getHid() {
		return hid;
	}

	public void setHid(long hid) {
		this.hid = hid;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public List<Claim> getClaims() {
		return claims;
	}

	public void setClaims(List<Claim> claims) {
		this.claims = claims;
	}

	@Override
	public String toString() {
		return "Hospital [hid=" + hid + ", name=" + name + ", city=" + city + ", address=" + address + "]";
	}
	
	
}
