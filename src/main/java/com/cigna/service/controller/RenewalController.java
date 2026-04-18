package com.cigna.service.controller;

import java.util.List;

import jakarta.persistence.*;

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
import com.cigna.service.entity.Renewal;
import com.cigna.service.model.User4;
import com.cigna.service.repository.CustomerDAO;
import com.cigna.service.repository.PolicyDAO;
import com.cigna.service.repository.RenewalDAO;

@RestController
public class RenewalController {

	@Autowired
	RenewalDAO rdao;
	
	@Autowired
	PolicyDAO pdao;
	
	
	@PostMapping(value = "/createRenewal")
	public Object createRenewal(@RequestBody User4 user) {
		if(pdao.getPolicyById(user.getPid())== null)
			return "No Policy Exists : " + user.getPid() ;
		return rdao.createRenewal(user.getRenewal(), user.getPid()) == true ? "Renewal Data inserted" : "Some Error Occured";
	}
	
	@GetMapping("/getRenewalById")
	public Object getRenewalById(@RequestParam long rid) {
		Renewal r = rdao.getRenewalbyId(rid);
		return r==null ? "No Renewal exists : "+rid : r;
	}
	
	@GetMapping("/getAllRenewal")
	public Object getAllRenewal() {
		List<Renewal> list = rdao.getAllRenewal();
		return list.size() == 0 ? "No Renewal exists" : list;
	}
	
	@DeleteMapping("/deleteRenewal")
	public String deleteRenewal(@RequestBody Renewal r) {
		
		return rdao.deleteRenewal(r.getRid()) == true ? "Renewal Data Deleted" : "Some Error Occrued : Renewal does not exist";
	}
	
	@PutMapping("/updateRenewal")
	public String updateRenewal(@RequestBody Renewal r) {
		
		return rdao.updateRenewal(r) == true ? "Renewal Data Updated" : "Some Error Occrued : Renewal does not exist";
	}
	
	
}
