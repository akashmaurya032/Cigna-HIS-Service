package com.cigna.service.repository;

import java.util.List;

import com.cigna.service.entity.HealthLocker;

public interface HealthLockerDAO {

	public boolean addHealthLocker(HealthLocker hl, long cid);

	public HealthLocker getHealthLockerbyId(long hid);

	public List<HealthLocker> getAllHealthLocker();
}
