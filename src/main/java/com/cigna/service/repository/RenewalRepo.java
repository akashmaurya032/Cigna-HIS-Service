package com.cigna.service.repository;

import java.util.List;

import jakarta.persistence.*;

import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.cigna.service.entity.Policy;
import com.cigna.service.entity.Renewal;

@Repository("RenewRepo")
@Transactional
public class RenewalRepo implements RenewalDAO{

	@PersistenceContext
	EntityManager em;

	@Override
	public boolean createRenewal(Renewal r, long pid) {
		Policy p = em.find(Policy.class, pid);
		r.setPolicy(p);
		System.out.println(r);
		try {
		em.persist(r);
		}
		catch (Exception exc) {
			exc.printStackTrace();
			return false;
		}
		return true;
	}

	@Override
	public boolean updateRenewal(Renewal r) {
		Renewal rt = em.find(Renewal.class, r.getRid());
		if(rt == null)
			return false;
		if(r.getRenewAmount() != 0)
			rt.setRenewAmount(r.getRenewAmount());
		
		if(r.getRenewDate() != null)
			rt.setRenewDate(r.getRenewDate());
		
		em.merge(rt);
		return true;
	}

	@Override
	public boolean deleteRenewal(long rid) {
		Renewal r=em.find(Renewal.class, rid);
		if(r != null)
		{
			em.remove(r);
			return true;
		}
		return false;
	}

	@Override
	public Renewal getRenewalbyId(long rid) {
		Renewal r = em.find(Renewal.class, rid);
		return r;
	}

	@Override
	public List<Renewal> getAllRenewal() {
		List<Renewal> list=em.createQuery("from Renewal r",Renewal.class).getResultList();
		return list;
	}
	
	
}
