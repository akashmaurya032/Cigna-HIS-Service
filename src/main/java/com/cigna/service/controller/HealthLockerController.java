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
import com.cigna.service.entity.HealthLocker;
import com.cigna.service.model.User5;
import com.cigna.service.repository.BrokerDAO;
import com.cigna.service.repository.CustomerDAO;
import com.cigna.service.repository.HealthLockerDAO;

@RestController
public class HealthLockerController {

	@Autowired
	HealthLockerDAO hdao;
	
	@Autowired
	CustomerDAO cdao;
	
	@PostMapping("/addHealthLocker")
	public String addHealthLocker(@RequestBody User5 user) {
		if(cdao.getCustomerbyId(user.getCid())==null)
			return "No Customer exists : "+user.getCid();
		
		System.out.println(user.getHl());
		return hdao.addHealthLocker(user.getHl(), user.getCid()) == true ? "HealthLocker Data Inserted" : "Some Error Occrued";
	}
	
	@GetMapping("/getHealthLockerById")
	public Object getHealthLockerById(@RequestParam long hid) {
		HealthLocker hl = hdao.getHealthLockerbyId(hid);
		return hl==null ? "No Broker exists : "+hid : hl;
	}
	
	@GetMapping("/getAllHealthLocker")
	public Object getAllHealthLocker() {
		List<HealthLocker> list = hdao.getAllHealthLocker();
		return list.size() == 0 ? "No HealthLocker exists" : list;
	}
	
}
