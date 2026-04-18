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
import com.cigna.service.entity.HealthPlan;
import com.cigna.service.repository.CustomerDAO;
import com.cigna.service.repository.HealthPlanDAO;

@RestController
public class HealthPlanController {

	@Autowired
	HealthPlanDAO hdao;
	
	
	@PostMapping(value = "/createHealthPlan")
	public Object createHealthPlan(@RequestBody HealthPlan h) {
		return hdao.crateHealthPlan(h) == true ? "HealthPlan Data inserted" : "Some Error Occured";
	}
	
	@GetMapping("/getHealthPlanById")
	public Object getHealthPlanById(@RequestParam long hid) {
		HealthPlan h = hdao.getHealthPlanbyId(hid);
		return h==null ? "No HealthPlan exists : "+hid : h;
	}
	
	@GetMapping("/getAllHealthPlan")
	public Object getAllHealthPlan() {
		List<HealthPlan> list = hdao.getAllHealthPlan();
		return list.size() == 0 ? "No HealthPlan exists" : list;
	}
	
	@DeleteMapping("/deleteHealthPlan")
	public String deleteHealthPlan(@RequestBody HealthPlan h) {
		
		return hdao.deleteHealthPlan(h.getHid()) == true ? "HealthPlan Data Deleted" : "Some Error Occrued : HealthPlan does not exist";
	}
	
	@PutMapping("/updateHealthPlan")
	public String updateHealthPlan(@RequestBody HealthPlan h) {
		
		return hdao.updateHealthPlan(h) == true ? "HealthPlan Data Updated" : "Some Error Occrued : HealthPlan does not exist";
	}
	
	
}
