package com.cigna.service.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.cigna.service.Service.JWTService;
import com.cigna.service.entity.Admin;
import com.cigna.service.entity.Customer;

@RestController
public class LoginController {

	@Autowired
	AuthenticationManager am;
	
	@Autowired
	JWTService jwtService;
	
	@PostMapping("/adminLogin")
	public String adminLogin(@RequestBody Admin admin) {
		System.out.println(admin);
		Authentication auth = am.authenticate(new UsernamePasswordAuthenticationToken(admin.getUsername(), admin.getPassword()));
		System.out.println(auth.getAuthorities().toArray()[0].toString());
		if(auth.isAuthenticated() && auth.getAuthorities().toArray()[0].toString().equals("ADMIN"))
		{
			
			return jwtService.generateToken(admin.getUsername());
		}
		return "Error"; 
	}
	
	@PostMapping("/customerLogin")
	public String customerLogin(@RequestBody Customer c) {
		System.out.println(c);
		Authentication auth = am.authenticate(new UsernamePasswordAuthenticationToken(Long.toString(c.getCid()), c.getPassword()));
		System.out.println(auth.getAuthorities().toArray()[0].toString());
		if(auth.isAuthenticated() && auth.getAuthorities().toArray()[0].toString().equals("CUST"))
		{
			
			return jwtService.generateToken(Long.toString(c.getCid()));
		}
		return "Error"; 
	}

}
