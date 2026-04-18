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

import com.cigna.service.entity.DentalPlan;

import com.cigna.service.repository.DentalPlanDAO;

@RestController
public class DentalPlanController {

	@Autowired
	DentalPlanDAO pdao;
	
	
	@PostMapping(value = "/createDentalPlan")
	public Object createDentalPlan(@RequestBody DentalPlan dp) {
		return pdao.createDentalPlan(dp) == true ? "DentalPlan Data inserted" : "Some Error Occured";
	}
	
	@GetMapping("/getDentalPlanById")
	public Object getDentalPlanById(@RequestParam long pid) {
		DentalPlan dp = pdao.getDentalPlanbyId(pid);
		return dp==null ? "No DentalPlan exists : "+pid : dp;
	}
	
	@GetMapping("/getAllDentalPlan")
	public Object getAllDentalPlan() {
		List<DentalPlan> list = pdao.getAllDentalPlan();
		return list.size() == 0 ? "No DentalPlan exists" : list;
	}
	
	@DeleteMapping("/deleteDentalPlan")
	public String deleteDentalPlan(@RequestBody DentalPlan dp) {
		
		return pdao.deleteDentalPlan(dp.getPid()) == true ? "DentalPlan Data Deleted" : "Some Error Occrued : DentalPlan does not exist";
	}
	
	@PutMapping("/updateDentalPlan")
	public String updateDentalPlan(@RequestBody DentalPlan dp) {
		
		return pdao.updateDentalPlan(dp) == true ? "DentalPlan Data Updated" : "Some Error Occrued : DentalPlan does not exist";
	}
	
	
}
