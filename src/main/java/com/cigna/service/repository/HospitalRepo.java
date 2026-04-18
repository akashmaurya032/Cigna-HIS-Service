package com.cigna.service.repository;

import java.util.List;

import jakarta.persistence.*;

import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.cigna.service.entity.Hospital;

@Repository("hosptitaldao")
@Transactional
public class HospitalRepo implements HospitalDAO{
	
	@PersistenceContext
	EntityManager em;

	@Override
	public boolean addHospital(Hospital h) {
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
	public boolean updateHospital(Hospital h) {
		Hospital ht = em.find(Hospital.class, h.getHid());
		if(ht == null)
			return false;
		if(h.getName() != null)
			ht.setName(h.getName());
		
		if(h.getAddress() != null)
			ht.setAddress(h.getAddress());
		
		em.merge(ht);
		return true;
	}

	@Override
	public boolean deleteHospital(long hid) {
		Hospital h=em.find(Hospital.class, hid);
		if(h != null)
		{
			em.remove(h);
			return true;
		}
		return false;
	}

	@Override
	public Hospital getHospitalbyId(long hid) {
		Hospital h = em.find(Hospital.class, hid);
		return h;
	}

	@Override
	public List<Hospital> getAllHospital() {
		List<Hospital> list=em.createQuery("from Hospital h",Hospital.class).getResultList();
		return list;
	}
	
	

}
