package com.cigna.service.repository;

import java.util.List;

import jakarta.persistence.*;

import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.cigna.service.entity.Provider;

@Repository("providerdao")
@Transactional
public class ProviderRepo implements ProviderDAO{

	@PersistenceContext
	EntityManager em;

	@Override
	public boolean addProvider(Provider p) {
		System.out.println(p);
		try {
		em.persist(p);
		}
		catch (Exception exc) {
			exc.printStackTrace();
			return false;
		}
		return true;
	}

	@Override
	public boolean updateProvider(Provider p) {
		Provider pt = em.find(Provider.class, p.getPid());
		if(pt == null)
			return false;
		if(p.getName() != null)
			pt.setName(p.getName());
		
		if(p.getPhone() != 0)
			pt.setPhone(p.getPhone());
		
		if(p.getAddress() != null)
			pt.setAddress(p.getAddress());
		
		if(p.getFacility() != null)
			pt.setFacility(p.getFacility());
		
		em.merge(pt);
		return true;
	}

	@Override
	public boolean deleteProvider(long pid) {
		Provider p=em.find(Provider.class, pid);
		if(p != null)
		{
			em.remove(p);
			return true;
		}
		return false;
	}

	@Override
	public Provider getProviderbyId(long pid) {
		Provider p = em.find(Provider.class, pid);
		return p;
	}

	@Override
	public List<Provider> getAllProvider() {
		List<Provider> list=em.createQuery("from Provider p",Provider.class).getResultList();
		return list;
	}
	
	
}
