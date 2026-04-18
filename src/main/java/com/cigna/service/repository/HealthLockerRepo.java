package com.cigna.service.repository;

import java.util.List;

import jakarta.persistence.*;

import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.cigna.service.entity.Customer;
import com.cigna.service.entity.HealthLocker;

@Repository("hlrepo")
@Transactional
public class HealthLockerRepo implements HealthLockerDAO{

	@PersistenceContext
	EntityManager em;

	@Override
	public boolean addHealthLocker(HealthLocker hl, long cid) {
		System.out.println(hl);
		Customer c=em.find(Customer.class, cid);
		hl.setCustomer(c);
		try {
		em.persist(hl);
		}
		catch (Exception exc) {
			exc.printStackTrace();
			return false;
		}
		return true;
	}

	@Override
	public HealthLocker getHealthLockerbyId(long hid) {
		HealthLocker h = em.find(HealthLocker.class, hid);
		return h;
	}

	@Override
	public List<HealthLocker> getAllHealthLocker() {
		List<HealthLocker> list=em.createQuery("from HealthLocker hl",HealthLocker.class).getResultList();
		return list;
	}
	
	
}
