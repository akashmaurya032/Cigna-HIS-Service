package com.cigna.service.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "healthplan")
public class HealthPlan {

	@Id
	@Column(name = "hid")
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long hid;
	@Column(name = "planName")
	private String planName;
	@Column(name = "coverageDetails")
	private String coverageDetails;
	
	public HealthPlan() {
		super();
	}

	public HealthPlan(String planName, String coverageDetails) {
		super();
		this.planName = planName;
		this.coverageDetails = coverageDetails;
	}

	public HealthPlan(long hid, String planName, String coverageDetails) {
		super();
		this.hid = hid;
		this.planName = planName;
		this.coverageDetails = coverageDetails;
	}

	public long getHid() {
		return hid;
	}

	public void setHid(long hid) {
		this.hid = hid;
	}

	public String getPlanName() {
		return planName;
	}

	public void setPlanName(String planName) {
		this.planName = planName;
	}

	public String getCoverageDetails() {
		return coverageDetails;
	}

	public void setCoverageDetails(String coverageDetails) {
		this.coverageDetails = coverageDetails;
	}

	@Override
	public String toString() {
		return "HealthPlan [hid=" + hid + ", planName=" + planName + ", coverageDetails=" + coverageDetails + "]";
	}
	
	
}
