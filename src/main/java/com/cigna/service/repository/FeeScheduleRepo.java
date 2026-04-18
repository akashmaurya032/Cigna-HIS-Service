package com.cigna.service.repository;

import java.util.List;

import jakarta.persistence.*;

import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.cigna.service.entity.FeeSchecule;

@Repository("FeeSchRepo")
@Transactional
public class FeeScheduleRepo implements FeeScheduleDAO{
	
	@PersistenceContext
	EntityManager em;

	@Override
	public boolean createFeeSchecule(FeeSchecule fs) {
		System.out.println(fs);
		try {
		em.persist(fs);
		}
		catch (Exception exc) {
			exc.printStackTrace();
			return false;
		}
		return true;
	}

	@Override
	public boolean updateFeeSchecule(FeeSchecule fs) {
		FeeSchecule fst = em.find(FeeSchecule.class, fs.getFid());
		if(fst == null)
			return false;
		if(fs.getCode() != null)
			fst.setCode(fs.getCode());
		
		if(fs.getDescription() != null)
			fst.setDescription(fs.getDescription());
		
		if(fs.getAmount() != 0)
			fst.setAmount(fs.getAmount());
		
		em.merge(fst);
		return true;
	}

	@Override
	public boolean deleteFeeSchecule(long fid) {
		FeeSchecule fs=em.find(FeeSchecule.class, fid);
		if(fs != null)
		{
			em.remove(fs);
			return true;
		}
		return false;
	}

	@Override
	public FeeSchecule getFeeScheculebyId(long fid) {
		FeeSchecule fs = em.find(FeeSchecule.class, fid);
		return fs;
	}

	@Override
	public List<FeeSchecule> getAllFeeSchecule() {
		List<FeeSchecule> list=em.createQuery("from FeeSchecule fs",FeeSchecule.class).getResultList();
		return list;
	}
	
	

}
