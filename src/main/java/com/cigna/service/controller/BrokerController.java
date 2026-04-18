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
import com.cigna.service.repository.BrokerDAO;

@RestController
public class BrokerController {

	@Autowired
	BrokerDAO bdao;
	
	@PostMapping("/addBroker")
	public String addBroker(@RequestBody Broker b) {
		System.out.println(b);
		return bdao.addBroker(b) == true ? "Broker Data Inserted" : "Some Error Occrued";
	}
	
	@GetMapping("/getBrokerById")
	public Object getBrokerById(@RequestParam long bid) {
		Broker b = bdao.getBrokerbyId(bid);
		return b==null ? "No Broker exists : "+bid : b;
	}
	
	@GetMapping("/getAllBrokers")
	public Object getAllBrokers() {
		List<Broker> list = bdao.getAllBroker();
		return list.size() == 0 ? "No Broker exists" : list;
	}
	
	@DeleteMapping("/deleteBroker")
	public String deleteEmployee(@RequestBody Broker b) {
		
		return bdao.deleteBroker(b.getBid()) == true ? "Broker Data Deleted" : "Some Error Occrued : Broker does not exist";
	}
	
	@PutMapping("/updateBroker")
	public String updateEmployee(@RequestBody Broker b) {
		
		return bdao.updateBroker(b) == true ? "Broker Data Updated" : "Some Error Occrued : Broker does not exist";
	}
}
