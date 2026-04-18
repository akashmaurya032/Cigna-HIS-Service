package com.cigna.service.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "healthrecord")
public class HealthRecord {

	@Id
	@Column(name = "hid")
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long hid;
	@Column(name = "recordName")
	private String recordName;
	@Column(name = "description")
	private String description;
	
	@ManyToOne
	@JoinColumn(name = "hlid", referencedColumnName = "hlid")
	private HealthLocker healthLocker;

	public HealthRecord() {
		super();
	}

	public HealthRecord(String recordName, String description) {
		super();
		this.recordName = recordName;
		this.description = description;
	}

	public HealthRecord(long hid, String recordName, String description, HealthLocker healthLocker) {
		super();
		this.hid = hid;
		this.recordName = recordName;
		this.description = description;
		this.healthLocker = healthLocker;
	}

	public long getHid() {
		return hid;
	}

	public void setHid(long hid) {
		this.hid = hid;
	}

	public String getRecordName() {
		return recordName;
	}

	public void setRecordName(String recordName) {
		this.recordName = recordName;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public HealthLocker getHealthLocker() {
		return healthLocker;
	}

	public void setHealthLocker(HealthLocker healthLocker) {
		this.healthLocker = healthLocker;
	}

	@Override
	public String toString() {
		return "HealthRecord [hid=" + hid + ", recordName=" + recordName + ", description=" + description + "]";
	}
	
	
	
}
