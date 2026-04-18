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

import com.cigna.service.entity.Customer;
import com.cigna.service.entity.Policy;
import com.cigna.service.model.User;
import com.cigna.service.repository.CustomerDAO;
import com.cigna.service.repository.PolicyDAO;

@RestController
public class PolicyController {

	@Autowired
	PolicyDAO pdao;
	
	@Autowired
	CustomerDAO cdao;
	
	@PostMapping("/createPolicy")
	public String createPolicy(@RequestBody Policy p) {
		System.out.println(p);
		return pdao.createPolicy(p) == true ? "Policy Data Inserted" : "Some Error Occrued";
	}
	
	@GetMapping("/getPolicyById")
	public Object getPolicyById(@RequestParam long id) {
		Policy p = pdao.getPolicyById(id);
		return p==null ? "No Policy exists : "+id : p;
	}
	
	@PutMapping("/assignPolicyToCustomer")
	public String assignPolicyToCustomer(@RequestBody User user) {
		
		Policy p = pdao.getPolicyById(user.getPid());
		if(p == null)
			return "No Policy exists : "+user.getPid();
		Customer c = cdao.getCustomerbyId(user.getCid());
		if(c == null)
			return "No Customer exists : "+user.getCid();
		
		return pdao.assignPolicyToCustomer(user.getPid(), user.getCid()) == true ? "Policy assigned to Customer " : "Some Error Occured";
	}
	
	@GetMapping("/getAllPolicy")
	public Object getAllPolicy() {
		List<Policy> list = pdao.getAllPolicy();
		return list.size() == 0 ? "No Policy exists" : list;
	}
	
	@DeleteMapping("/deletePolicy")
	public String deletePolicy(@RequestBody Policy p) {
		
		return pdao.deletePolicy(p.getPid()) == true ? "Policy Data Deleted" : "Some Error Occrued : Policy does not exist";
	}
	
	@PutMapping("/updatePolicy")
	public String updatePolicy(@RequestBody Policy p) {
		
		return pdao.updatePolicy(p) == true ? "Policy Data Updated" : "Some Error Occrued : Policy does not exist";
	}
}
