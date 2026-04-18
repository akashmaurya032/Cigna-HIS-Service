package com.cigna.service.entity;

import java.util.Set;

import jakarta.persistence.*;

import com.fasterxml.jackson.annotation.JsonBackReference;

@Entity
@Table(name = "customer")
public class Customer {
	@Id
	@Column(name = "cid")
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long cid;
	@Column(name = "name")
	private String name;
	@Column(name = "email", nullable = false, unique = true)
	private String email;
	@Column(name = "password")
	private String password;
	@Column(name = "phone")
	private long phone;
	@Column(name = "isEmailAuthenticated")
	private boolean isEmailAuthenticated;
	
	@OneToMany(mappedBy = "customer")
	@JsonBackReference(value = "customer-policy")
	private Set<Policy> policies;
	
	@OneToMany(mappedBy = "customer")
	@JsonBackReference(value = "customer-payment")
	private Set<Payment> payments;
	
	@OneToOne(mappedBy = "customer")
	@JsonBackReference(value = "Customer-HealthLocker")
	private HealthLocker healthLocker;
	

	
	public Customer() {
		System.out.println("default const in Customer");
	}



	public Customer(String name, String email, String password, long phone, boolean isEmailAuthenticated) {
		super();
		this.name = name;
		this.email = email;
		this.password = password;
		this.phone = phone;
		this.isEmailAuthenticated = isEmailAuthenticated;
	}




	public Customer(long cid, String name, String email, String password, long phone, boolean isEmailAuthenticated,
			Set<Policy> policies, Set<Payment> payments, HealthLocker healthLocker) {
		super();
		this.cid = cid;
		this.name = name;
		this.email = email;
		this.password = password;
		this.phone = phone;
		this.isEmailAuthenticated = isEmailAuthenticated;
		this.policies = policies;
		this.payments = payments;
		this.healthLocker = healthLocker;
	}



	public long getCid() {
		return cid;
	}



	public void setCid(long cid) {
		this.cid = cid;
	}



	public String getName() {
		return name;
	}



	public void setName(String name) {
		this.name = name;
	}



	public String getEmail() {
		return email;
	}



	public void setEmail(String email) {
		this.email = email;
	}



	public String getPassword() {
		return password;
	}



	public void setPassword(String password) {
		this.password = password;
	}



	public long getPhone() {
		return phone;
	}



	public void setPhone(long phone) {
		this.phone = phone;
	}



	public boolean getIsEmailAuthenticated() {
		return isEmailAuthenticated;
	}



	public void setIsEmailAuthenticated(boolean isEmailAuthenticated) {
		this.isEmailAuthenticated = isEmailAuthenticated;
	}



	public Set<Policy> getPolicies() {
		return policies;
	}



	public void setPolicies(Set<Policy> policies) {
		this.policies = policies;
	}



	public Set<Payment> getPayments() {
		return payments;
	}



	public void setPayments(Set<Payment> payments) {
		this.payments = payments;
	}



	public HealthLocker getHealthLocker() {
		return healthLocker;
	}



	public void setHealthLocker(HealthLocker healthLocker) {
		this.healthLocker = healthLocker;
	}



	@Override
	public String toString() {
		return "Customer [cid=" + cid + ", name=" + name + ", email=" + email + ", password=" + password + ", phone="
				+ phone + ", isEmailAuthenticated=" + isEmailAuthenticated + "]";
	}



	
	
	
	
	

}
