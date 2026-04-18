package com.cigna.service.repository;

import java.util.List;

import com.cigna.service.entity.Broker;

public interface BrokerDAO {

	public boolean addBroker(Broker b);
	
	public boolean updateBroker(Broker b);
	
	public boolean deleteBroker(long bid);
	
	public Broker getBrokerbyId(long bid);
	
	public List<Broker> getAllBroker();
}
