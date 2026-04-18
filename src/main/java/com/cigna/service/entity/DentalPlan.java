package com.cigna.service.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "dentalplan")
public class DentalPlan {

	@Id
	@Column(name = "pid")
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long pid;
	@Column(name = "planName")
	private String planName;
	@Column(name = "description")
	private String description;
	@Column(name = "coverageAmount")
	private double coverageAmount;
	
	
	public DentalPlan() {
		super();
	}


	public DentalPlan(String planName, String description, double coverageAmount) {
		super();
		this.planName = planName;
		this.description = description;
		this.coverageAmount = coverageAmount;
	}


	public DentalPlan(long pid, String planName, String description, double coverageAmount) {
		super();
		this.pid = pid;
		this.planName = planName;
		this.description = description;
		this.coverageAmount = coverageAmount;
	}


	public long getPid() {
		return pid;
	}


	public void setPid(long pid) {
		this.pid = pid;
	}


	public String getPlanName() {
		return planName;
	}


	public void setPlanName(String planName) {
		this.planName = planName;
	}


	public String getDescription() {
		return description;
	}


	public void setDescription(String description) {
		this.description = description;
	}


	public double getCoverageAmount() {
		return coverageAmount;
	}


	public void setCoverageAmount(double coverageAmount) {
		this.coverageAmount = coverageAmount;
	}


	@Override
	public String toString() {
		return "DentalPlan [pid=" + pid + ", planName=" + planName + ", description=" + description
				+ ", coverageAmount=" + coverageAmount + "]";
	}
	
	
}
