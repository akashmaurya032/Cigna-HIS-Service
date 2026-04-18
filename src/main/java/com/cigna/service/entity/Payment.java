package com.cigna.service.entity;

import jakarta.persistence.*;

import com.fasterxml.jackson.annotation.JsonBackReference;

@Entity
@Table(name = "payment")
public class Payment {

	@Id
	@Column(name = "pid")
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long pid;
	@Column(name = "amount")
	private double amount;
	@Column(name = "receipt")
	private String receipt;
	@Column(name = "status")
	private String status;
	
	@ManyToOne
	@JoinColumn(name = "cid", referencedColumnName = "cid")
	@JsonBackReference(value = "Payment-Customer")
	private Customer customer;

	
	
	public Payment() {
		super();
	}


	public Payment(double amount, String receipt, String status) {
		super();
		this.amount = amount;
		this.receipt = receipt;
		this.status = status;
	}

	

	public Payment(double amount, String receipt, String status, Customer customer) {
		super();
		this.amount = amount;
		this.receipt = receipt;
		this.status = status;
		this.customer = customer;
	}


	public Payment(long pid, double amount, String receipt, String status, Customer customer) {
		super();
		this.pid = pid;
		this.amount = amount;
		this.receipt = receipt;
		this.status = status;
		this.customer = customer;
	}


	public long getPid() {
		return pid;
	}


	public void setPid(long pid) {
		this.pid = pid;
	}


	public double getAmount() {
		return amount;
	}


	public void setAmount(double amount) {
		this.amount = amount;
	}


	public String getReceipt() {
		return receipt;
	}


	public void setReceipt(String receipt) {
		this.receipt = receipt;
	}


	public String getStatus() {
		return status;
	}


	public void setStatus(String status) {
		this.status = status;
	}


	public Customer getCustomer() {
		return customer;
	}


	public void setCustomer(Customer customer) {
		this.customer = customer;
	}


	@Override
	public String toString() {
		return "Payment [pid=" + pid + ", amount=" + amount + ", receipt=" + receipt + ", status=" + status + "]";
	}
	
	
	
	
}
