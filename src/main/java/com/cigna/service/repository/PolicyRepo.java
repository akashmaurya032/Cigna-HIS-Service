package com.cigna.service.repository;

import java.util.List;

import jakarta.persistence.*;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.cigna.service.entity.Broker;
import com.cigna.service.entity.Customer;
import com.cigna.service.entity.Policy;

@Repository("policydao")
@Transactional
public class PolicyRepo implements PolicyDAO{

	@PersistenceContext
	EntityManager em;
	
	@Override
	public boolean createPolicy(Policy p) {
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
	public boolean assignPolicyToCustomer(long pid, long cid) {
		Customer c = em.find(Customer.class, cid);
		Policy p = em.find(Policy.class, pid);
		p.setCustomer(c);
		return true;
	}

	@Override
	public Policy getPolicyById(long pid) {
		Policy p = em.find(Policy.class, pid);
		return p;
	}

	@Override
	public boolean updatePolicy(Policy p) {
		Policy pt = em.find(Policy.class, p.getPid());
		if(pt == null)
			return false;
		if(p.getPremium() != 0)
			pt.setPremium(p.getPremium());
		
		if(p.getType() != null)
			pt.setType(p.getType());
		
		em.merge(pt);
		return true;
	}

	@Override
	public boolean deletePolicy(long pid) {
		Policy p=em.find(Policy.class, pid);
		if(p != null)
		{
			em.remove(p);
			return true;
		}
		return false;
	}

	@Override
	public List<Policy> getAllPolicy() {
		List<Policy> list=em.createQuery("from Policy p",Policy.class).getResultList();
		return list;
	}

}
