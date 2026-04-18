package com.cigna.service.repository;

import java.util.List;

import com.cigna.service.entity.DentalPlan;

public interface DentalPlanDAO {

    public boolean createDentalPlan(DentalPlan dp);
	
	public boolean updateDentalPlan(DentalPlan dp);
	
	public boolean deleteDentalPlan(long pid);
	
	public DentalPlan getDentalPlanbyId(long pid);
	
	public List<DentalPlan> getAllDentalPlan();
}
