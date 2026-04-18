package com.cigna.service.repository;

import java.util.List;

import jakarta.persistence.*;

import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.cigna.service.entity.Broker;

@Repository("bkdao")
@Transactional
public class BrokerRepo implements BrokerDAO{

	@PersistenceContext
	EntityManager em;
	
	@Override
	public boolean addBroker(Broker b) {
		System.out.println(b);
		try {
		em.persist(b);
		}
		catch (Exception exc) {
			exc.printStackTrace();
			return false;
		}
		return true;
	}

	@Override
	public boolean updateBroker(Broker b) {
		Broker bt = em.find(Broker.class, b.getBid());
		if(bt == null)
			return false;
		if(b.getCompany() != null)
			bt.setCompany(b.getCompany());
		
		if(b.getName() != null)
			bt.setName(b.getName());
		
		if(b.getContactDetails() != null)
			bt.setContactDetails(b.getContactDetails());
		
		em.merge(bt);
		return true;
	}

	@Override
	public boolean deleteBroker(long bid) {
		Broker b=em.find(Broker.class, bid);
		if(b != null)
		{
			em.remove(b);
			return true;
		}
		return false;
	}

	@Override
	public Broker getBrokerbyId(long bid) {
		Broker b = em.find(Broker.class, bid);
		return b;
	}

	@Override
	public List<Broker> getAllBroker() {
		List<Broker> list=em.createQuery("from Broker b",Broker.class).getResultList();
		return list;
	}

}
