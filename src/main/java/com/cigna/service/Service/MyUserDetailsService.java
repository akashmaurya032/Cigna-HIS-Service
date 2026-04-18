package com.cigna.service.Service;

import jakarta.persistence.*;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.cigna.service.entity.Admin;
import com.cigna.service.entity.Customer;
import com.cigna.service.model.UserDetailsAdmin;
import com.cigna.service.model.UserDetailsCustomer;

@Service
public class MyUserDetailsService implements UserDetailsService{

	@PersistenceContext
	EntityManager em;
	
	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		Admin ad = em.find(Admin.class, username);
		System.out.println(ad);
		if(ad != null)
			return new UserDetailsAdmin(ad);
		
		Customer c = em.find(Customer.class, Long.parseLong(username));
		System.out.println(c);
		if(c != null)
			return new UserDetailsCustomer(c);
		
		throw new UsernameNotFoundException(username+" : User not found");
	}

}
