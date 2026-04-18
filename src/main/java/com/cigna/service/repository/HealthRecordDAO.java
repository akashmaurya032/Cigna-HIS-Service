package com.cigna.service.repository;

import java.util.List;


import com.cigna.service.entity.HealthRecord;

public interface HealthRecordDAO {

	public boolean createOrUpdateHealthRecord(HealthRecord h, long hlid);
	
	public boolean deleteHealthRecord(long hid);
	
	public HealthRecord getHealthRecordbyId(long hid);
	
	public List<HealthRecord> getAllHealthRecord();
}
