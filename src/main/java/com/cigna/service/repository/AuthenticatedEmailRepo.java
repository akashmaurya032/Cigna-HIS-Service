package com.cigna.service.repository;

import java.util.List;

import jakarta.persistence.*;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.cigna.service.entity.AuthenticatedEmail;

@Repository("arepo")
@Transactional
public class AuthenticatedEmailRepo implements AuthenticatedEmainDAO{

	@PersistenceContext
	EntityManager em;

	@Override
	public boolean addAuthenticatedEmail(AuthenticatedEmail email) {
		System.out.println(email);
		email.setPassword(new BCryptPasswordEncoder(12).encode(email.getPassword()));
		try {
		em.persist(email);
		}
		catch (Exception exc) {
			exc.printStackTrace();
			return false;
		}
		return true;
	}

	@Override
	public boolean updateAuthenticatedEmail(AuthenticatedEmail email) {
		AuthenticatedEmail at = em.find(AuthenticatedEmail.class, email.getSid());
		if(at == null)
			return false;
		if(email.getEmail() != null)
			at.setEmail(email.getEmail());
		
		if(email.getPassword() != null)
			at.setPassword(new BCryptPasswordEncoder(12).encode(email.getPassword()));
		
		em.merge(at);
		return true;
	}

	@Override
	public boolean deleteAuthenticatedEmail(long aid) {
		AuthenticatedEmail a=em.find(AuthenticatedEmail.class, aid);
		if(a != null)
		{
			em.remove(a);
			return true;
		}
		return false;
	}

	@Override
	public AuthenticatedEmail getAuthenticatedEmailbyId(long aid) {
		AuthenticatedEmail a = em.find(AuthenticatedEmail.class, aid);
		return a;
	}

	@Override
	public List<AuthenticatedEmail> getAllAuthenticatedEmail() {
		List<AuthenticatedEmail> list=em.createQuery("from AuthenticatedEmail a",AuthenticatedEmail.class).getResultList();
		return list;
	}
	
	
}
