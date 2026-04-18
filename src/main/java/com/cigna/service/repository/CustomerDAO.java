package com.cigna.service.repository;

import java.util.List;

import com.cigna.service.entity.Broker;
import com.cigna.service.entity.Customer;

public interface CustomerDAO {

	public boolean addCustomer(Customer c);
	
	public boolean updateCustomer(Customer c);
	
	public boolean deleteCustomer(long cid);
	
	public Customer getCustomerbyId(long cid);
	
	public List<Customer> getAllCustomer();
	
	public boolean authenticateCustomerEmail(Customer c);
}
