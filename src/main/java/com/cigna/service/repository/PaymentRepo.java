package com.cigna.service.repository;

import jakarta.persistence.*;

import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.cigna.service.entity.Customer;
import com.cigna.service.entity.Payment;

@Repository("paymentdao")
@Transactional
public class PaymentRepo {

	@PersistenceContext
	EntityManager em;
	
	public boolean processPayment(double amount, long cid) {
		Customer c = em.find(Customer.class, cid);
		Payment payment = new Payment(amount, "payment-receipt", "Success", c);
		try {
			em.persist(payment);
		}catch (Exception e) {
			e.printStackTrace();
			return false;
		}
		
		return true;
	}
}
