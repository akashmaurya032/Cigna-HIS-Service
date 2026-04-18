package com.cigna.service.repository;

import java.util.List;

import com.cigna.service.entity.AuthenticatedEmail;

public interface AuthenticatedEmainDAO {

public boolean addAuthenticatedEmail(AuthenticatedEmail email);
	
	public boolean updateAuthenticatedEmail(AuthenticatedEmail email);
	
	public boolean deleteAuthenticatedEmail(long aid);
	
	public AuthenticatedEmail getAuthenticatedEmailbyId(long aid);
	
	public List<AuthenticatedEmail> getAllAuthenticatedEmail();
}
