package com.cigna.service.repository;

import java.util.List;

import jakarta.persistence.*;

import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.cigna.service.entity.DentalPlan;

@Repository("dentalplanrepo")
@Transactional
public class DentalPlanRepo implements DentalPlanDAO{
	
	@PersistenceContext
	EntityManager em;

	@Override
	public boolean createDentalPlan(DentalPlan dp) {
		System.out.println(dp);
		try {
		em.persist(dp);
		}
		catch (Exception exc) {
			exc.printStackTrace();
			return false;
		}
		return true;
	}

	@Override
	public boolean updateDentalPlan(DentalPlan dp) {
		DentalPlan dpt = em.find(DentalPlan.class, dp.getPid());
		if(dpt == null)
			return false;
		if(dp.getPlanName() != null)
			dpt.setPlanName(dp.getPlanName());
		
		if(dp.getDescription() != null)
			dpt.setDescription(dp.getDescription());
		
		if(dp.getCoverageAmount() != 0)
			dpt.setCoverageAmount(dp.getCoverageAmount());
		
		em.merge(dpt);
		return true;
	}

	@Override
	public boolean deleteDentalPlan(long pid) {
		DentalPlan dp=em.find(DentalPlan.class, pid);
		if(dp != null)
		{
			em.remove(dp);
			return true;
		}
		return false;
	}

	@Override
	public DentalPlan getDentalPlanbyId(long pid) {
		DentalPlan dp = em.find(DentalPlan.class, pid);
		return dp;
	}

	@Override
	public List<DentalPlan> getAllDentalPlan() {
		List<DentalPlan> list=em.createQuery("from DentalPlan dp",DentalPlan.class).getResultList();
		return list;
	}
	
	

}
