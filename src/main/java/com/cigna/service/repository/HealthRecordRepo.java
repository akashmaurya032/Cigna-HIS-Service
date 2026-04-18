package com.cigna.service.repository;

import java.util.List;

import jakarta.persistence.*;

import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.cigna.service.entity.HealthLocker;
import com.cigna.service.entity.HealthRecord;

@Repository("HRdao")
@Transactional
public class HealthRecordRepo implements HealthRecordDAO{

	@PersistenceContext
	EntityManager em;

	@Override
	public boolean createOrUpdateHealthRecord(HealthRecord h, long hlid) {
		HealthLocker hl = em.find(HealthLocker.class, hlid);
		h.setHealthLocker(hl);
		System.out.println(h);
		try {
		em.merge(h);
		}
		catch (Exception exc) {
			exc.printStackTrace();
			return false;
		}
		return true;
	}

	@Override
	public boolean deleteHealthRecord(long hid) {
		HealthRecord hr=em.find(HealthRecord.class, hid);
		if(hr != null)
		{
			em.remove(hr);
			return true;
		}
		return false;
	}

	@Override
	public HealthRecord getHealthRecordbyId(long hid) {
		HealthRecord hr = em.find(HealthRecord.class, hid);
		return hr;
	}

	@Override
	public List<HealthRecord> getAllHealthRecord() {
		List<HealthRecord> list=em.createQuery("from HealthRecord hr",HealthRecord.class).getResultList();
		return list;
	}
	
	
}
