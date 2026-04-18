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
import com.cigna.service.entity.Claim;
import com.cigna.service.entity.Customer;
import com.cigna.service.entity.Hospital;
import com.cigna.service.entity.Policy;
import com.cigna.service.model.User;
import com.cigna.service.model.User1;
import com.cigna.service.model.User2;
import com.cigna.service.repository.ClaimDAO;
import com.cigna.service.repository.CustomerDAO;
import com.cigna.service.repository.HospitalDAO;
import com.cigna.service.repository.PolicyDAO;

@RestController
public class ClaimController {

	@Autowired
	ClaimDAO cdao;
	
	@Autowired
	PolicyDAO pdao;
	
	@Autowired
	HospitalDAO hdao;
	
	
	
	@PostMapping(value = "/createClaim")
	public Object createClaim(@RequestBody User1 user) {
		if(pdao.getPolicyById(user.getPid()) == null)
			return "No Policy Exists : "+user.getPid();
		
		if(hdao.getHospitalbyId(user.getHid()) == null)
			return "No Hospital Exists : "+user.getHid(); 
		
		return cdao.createClaim(user.getClaim(), user.getPid(), user.getHid()) == true ? "Claim Data inserted" : "Some Error Occured";
	}
	
	@GetMapping("/getClaimById")
	public Object getClaimById(@RequestParam long cid) {
		Claim c = cdao.getClaimbyId(cid);
		return c==null ? "No Claim exists : "+cid : c;
	}
	
	@GetMapping("/getAllClaim")
	public Object getAllClaim() {
		List<Claim> list = cdao.getAllClaim();
		return list.size() == 0 ? "No Claim exists" : list;
	}
	
	@DeleteMapping("/deleteClaim")
	public String deleteClaim(@RequestBody Claim c) {
		
		return cdao.deleteClaim(c.getCid()) == true ? "Claim Data Deleted" : "Some Error Occrued : Claim does not exist";
	}
	
	@PutMapping("/updateClaim")
	public String updateClaim(@RequestBody Claim c) {
		
		return cdao.updateClaim(c) == true ? "Claim Data Updated" : "Some Error Occrued : Claim does not exist";
	}
	
	@PutMapping("/assignPolicyAndHospitalToClaim")
	public String assignPolicyAndHospitalToClaim(@RequestBody User2 user) {
		
		Policy p = pdao.getPolicyById(user.getPid());
		if(p == null)
			return "No Policy exists : "+user.getPid();
		Hospital h = hdao.getHospitalbyId(user.getHid());
		if(h == null)
			return "No Hospital exists : "+user.getHid();
		Claim c = cdao.getClaimbyId(user.getClid());
		if(c == null)
			return "No Claim exists : "+user.getClid();
		
		return cdao.assignPolicyAndHospitalToClaim(user.getClid(), user.getPid(), user.getHid()) == true ? "Policy and Hospital assigned to Claim " : "Some Error Occured";
	}
	
	
}
