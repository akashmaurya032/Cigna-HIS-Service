package com.cigna.service.repository;

import java.util.List;

import jakarta.persistence.*;

import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.cigna.service.entity.Broker;
import com.cigna.service.entity.Claim;
import com.cigna.service.entity.Customer;
import com.cigna.service.entity.Hospital;
import com.cigna.service.entity.Policy;

@Repository("claimrepo")
@Transactional
public class ClaimRepo implements ClaimDAO{

	@PersistenceContext
	EntityManager em;
	
	@Override
	public boolean createClaim(Claim c, long policyId, long hospitalId) {
		System.out.println(c);
		Policy p = em.find(Policy.class, policyId);
		Hospital h = em.find(Hospital.class, hospitalId);
		
		c.setPolicy(p);
		c.setHospital(h);
		
		try {
		em.persist(c);
		}
		catch (Exception exc) {
			exc.printStackTrace();
			return false;
		}
		return true;
	}

	@Override
	public boolean updateClaim(Claim c) {
		Claim ct = em.find(Claim.class, c.getCid());
		if(ct == null)
			return false;
		if(c.getClaimAmount() != 0)
			ct.setClaimAmount(c.getClaimAmount());
		
		if(c.getClaimDate() != null)
			ct.setClaimDate(c.getClaimDate());
		
		if(c.getStatus() != null)
			ct.setStatus(c.getStatus());
		
		em.merge(ct);
		return true;
	}

	@Override
	public boolean deleteClaim(long cid) {
		Claim c=em.find(Claim.class, cid);
		if(c != null)
		{
			em.remove(c);
			return true;
		}
		return false;
	}

	@Override
	public Claim getClaimbyId(long cid) {
		Claim c = em.find(Claim.class, cid);
		return c;
	}

	@Override
	public List<Claim> getAllClaim() {
		List<Claim> list=em.createQuery("from Claim c",Claim.class).getResultList();
		return list;
	}

	@Override
	public boolean assignPolicyAndHospitalToClaim(long clId, long pid, long hid) {
		Claim c = em.find(Claim.class, clId);
		Policy p = em.find(Policy.class, pid);
		Hospital h = em.find(Hospital.class, hid);
		c.setHospital(h);
		c.setPolicy(p);
		return true;
	}

	
}
