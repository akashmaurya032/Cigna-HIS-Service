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

import com.cigna.service.entity.AuthenticatedEmail;
import com.cigna.service.entity.Broker;
import com.cigna.service.entity.Customer;
import com.cigna.service.repository.AuthenticatedEmainDAO;
import com.cigna.service.repository.CustomerDAO;

@RestController
public class AuthenticatedEmailController {

	@Autowired
	AuthenticatedEmainDAO adao;
	
	
	@PostMapping(value = "/addAuthenticatedEmail")
	public Object addAuthenticatedEmail(@RequestBody AuthenticatedEmail a) {
		return adao.addAuthenticatedEmail(a) == true ? "AuthenticatedEmail Data inserted" : "Some Error Occured";
	}
	
	@GetMapping("/getAuthenticatedEmailById")
	public Object getAuthenticatedEmailById(@RequestParam long aid) {
		AuthenticatedEmail a = adao.getAuthenticatedEmailbyId(aid);
		return a==null ? "No AuthenticatedEmail exists : "+aid : a;
	}
	
	@GetMapping("/getAllAuthenticatedEmail")
	public Object getAllAuthenticatedEmail() {
		List<AuthenticatedEmail> list = adao.getAllAuthenticatedEmail();
		return list.size() == 0 ? "No AuthenticatedEmail exists" : list;
	}
	
	@DeleteMapping("/deleteAuthenticatedEmail")
	public String deleteAuthenticatedEmail(@RequestBody AuthenticatedEmail a) {
		
		return adao.deleteAuthenticatedEmail(a.getSid()) == true ? "AuthenticatedEmail Data Deleted" : "Some Error Occrued : AuthenticatedEmail does not exist";
	}
	
	@PutMapping("/updateAuthenticatedEmail")
	public String updateAuthenticatedEmail(@RequestBody AuthenticatedEmail a) {
		
		return adao.updateAuthenticatedEmail(a) == true ? "AuthenticatedEmail Data Updated" : "Some Error Occrued : AuthenticatedEmail does not exist";
	}
	
	
}
