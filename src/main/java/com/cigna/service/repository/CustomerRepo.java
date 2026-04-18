package com.cigna.service.repository;


import java.util.HashSet;
import java.util.List;
import java.util.Set;

import jakarta.persistence.*;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.cigna.service.entity.AuthenticatedEmail;
import com.cigna.service.entity.Broker;
import com.cigna.service.entity.Customer;
import com.cigna.service.entity.HealthLocker;
import com.cigna.service.entity.Payment;
import com.cigna.service.entity.Policy;

@Repository(value = "cdao")
@Transactional
public class CustomerRepo implements CustomerDAO{

	@PersistenceContext
	EntityManager em;
	
	@Autowired
	AuthenticatedEmainDAO adao;
	
	@Override
	public boolean addCustomer(Customer c) {
		c.setPassword(new BCryptPasswordEncoder(12).encode(c.getPassword()));
		//Customer c = new Customer(c1.getName(), c1.getEmail(), c1.getPassword(), c1.getPhone(), c1.isEmailAuthenticated());
		System.out.println(c);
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
	public boolean updateCustomer(Customer c) {
		Customer ct = em.find(Customer.class, c.getCid());
		if(ct == null)
			return false;
		if(c.getEmail() != null)
			ct.setEmail(c.getEmail());
		
		if(c.getIsEmailAuthenticated() != false)
			ct.setIsEmailAuthenticated(c.getIsEmailAuthenticated());
		
		if(c.getName() != null)
			ct.setName(c.getName());
		
		if(c.getPhone() != 0)
			ct.setPhone(c.getPhone());
		
		if(c.getPassword() != null)
			ct.setPassword(new BCryptPasswordEncoder(12).encode(c.getPassword()));
		
		em.merge(ct);
		return true;
	}

	@Override
	public boolean deleteCustomer(long cid) {
		Customer c =em.find(Customer.class, cid);
		if(c != null)
		{
			em.remove(c);
			return true;
		}
		return false;
	}

	@Override
	public Customer getCustomerbyId(long cid) {
		Customer c = em.find(Customer.class, cid);
		return c;
	}

	@Override
	public List<Customer> getAllCustomer() {
		List<Customer> list=em.createQuery("from Customer c",Customer.class).getResultList();
		return list;
	}

	@Override
	public boolean authenticateCustomerEmail(Customer c) {
		Customer c1 = em.find(Customer.class, c.getCid());
		AuthenticatedEmail am = new AuthenticatedEmail(c1.getEmail(), c1.getPassword());
		c1.setIsEmailAuthenticated(true);
		return adao.addAuthenticatedEmail(am);
	}

}
