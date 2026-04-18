package com.cigna.service.repository;

import java.util.List;

import jakarta.persistence.*;

import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.cigna.service.entity.HealthPlan;

@Repository("healthplanrepo")
@Transactional
public class HealthPlanRepo implements HealthPlanDAO{

	@PersistenceContext
	EntityManager em;

	@Override
	public boolean crateHealthPlan(HealthPlan h) {
		System.out.println(h);
		try {
		em.persist(h);
		}
		catch (Exception exc) {
			exc.printStackTrace();
			return false;
		}
		return true;
	}

	@Override
	public boolean updateHealthPlan(HealthPlan h) {
		HealthPlan ht = em.find(HealthPlan.class, h.getHid());
		if(ht == null)
			return false;
		if(h.getPlanName() != null)
			ht.setPlanName(h.getPlanName());
		
		if(h.getCoverageDetails() != null)
			ht.setCoverageDetails(h.getCoverageDetails());
		
		em.merge(ht);
		return true;
	}

	@Override
	public boolean deleteHealthPlan(long hid) {
		HealthPlan h=em.find(HealthPlan.class, hid);
		if(h != null)
		{
			em.remove(h);
			return true;
		}
		return false;
	}

	@Override
	public HealthPlan getHealthPlanbyId(long hid) {
		HealthPlan h = em.find(HealthPlan.class, hid);
		return h;
	}

	@Override
	public List<HealthPlan> getAllHealthPlan() {
		List<HealthPlan> list=em.createQuery("from HealthPlan h",HealthPlan.class).getResultList();
		return list;
	}
	
	
}
