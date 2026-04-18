package com.cigna.service.repository;

import java.util.List;

import com.cigna.service.entity.Policy;

public interface PolicyDAO {

	public boolean createPolicy(Policy p);

	public boolean updatePolicy(Policy p);

	public boolean deletePolicy(long pid);

	public Policy getPolicyById(long pid);
	
	public List<Policy> getAllPolicy();
	
	public boolean assignPolicyToCustomer(long pid, long cid);
}
