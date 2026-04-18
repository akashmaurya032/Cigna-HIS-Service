package com.cigna.service.model;

import java.util.Collection;
import java.util.Collections;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import com.cigna.service.entity.Admin;
import com.cigna.service.entity.Customer;

public class UserDetailsCustomer implements UserDetails{

private Customer cust;
	
	public UserDetailsCustomer(Customer cust) {
		this.cust = cust;
	}

	@Override
	public Collection<? extends GrantedAuthority> getAuthorities() {
		// TODO Auto-generated method stub
		return Collections.singleton(new SimpleGrantedAuthority("CUST"));
	}

	@Override
	public String getPassword() {
		return cust.getPassword();
	}

	@Override
	public String getUsername() {
		return Long.toString(cust.getCid());
	}

	@Override
	public boolean isAccountNonExpired() {
		// TODO Auto-generated method stub
		return true;
	}

	@Override
	public boolean isAccountNonLocked() {
		// TODO Auto-generated method stub
		return true;
	}

	@Override
	public boolean isCredentialsNonExpired() {
		// TODO Auto-generated method stub
		return true;
	}

	@Override
	public boolean isEnabled() {
		// TODO Auto-generated method stub
		return true;
	}

}
