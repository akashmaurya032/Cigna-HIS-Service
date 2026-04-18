package com.cigna.service.repository;

import java.util.List;


import com.cigna.service.entity.HealthPlan;

public interface HealthPlanDAO {

	public boolean crateHealthPlan(HealthPlan h);

	public boolean updateHealthPlan(HealthPlan h);

	public boolean deleteHealthPlan(long hid);

	public HealthPlan getHealthPlanbyId(long hid);

	public List<HealthPlan> getAllHealthPlan();
}
