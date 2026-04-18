package com.cigna.service.controller;

import java.util.List;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.cigna.service.entity.Broker;
import com.cigna.service.entity.Customer;
import com.cigna.service.model.User6;
import com.cigna.service.repository.CustomerDAO;
import com.cigna.service.repository.PaymentRepo;

@RestController
public class PaymentController {

	@Autowired
	CustomerDAO cdao;
	
	@Autowired
	PaymentRepo pdao;
	
	
	@PostMapping(value = "/processPayment")
	public String processPayment(@RequestBody User6 user) {
		
		if(cdao.getCustomerbyId(user.getCid()) == null)
			return "No Customer exists : " + user.getCid();
		if(user.getAmount() <= 0 )
			return "can't process payment of Rupee 0"; 
		return pdao.processPayment(user.getAmount(), user.getCid()) == true ? "Payment of Rupees : "+user.getAmount()+" processed for Customer : "+user.getCid() : "Payment Failed";
	}
	
	
	
}
