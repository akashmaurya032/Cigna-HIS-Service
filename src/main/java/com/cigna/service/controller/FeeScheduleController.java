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
import com.cigna.service.entity.FeeSchecule;
import com.cigna.service.repository.CustomerDAO;
import com.cigna.service.repository.FeeScheduleDAO;

@RestController
public class FeeScheduleController {

	@Autowired
	FeeScheduleDAO fdao;
	
	
	@PostMapping(value = "/createFeeSchecule")
	public Object createFeeSchedule(@RequestBody FeeSchecule fs) {
		return fdao.createFeeSchecule(fs) == true ? "FeeSchedule Data inserted" : "Some Error Occured";
	}
	
	@GetMapping("/getFeeScheduleById")
	public Object getFeeScheduleById(@RequestParam long fid) {
		FeeSchecule fs = fdao.getFeeScheculebyId(fid);
		return fs==null ? "No FeeSchedule exists : "+fid : fs;
	}
	
	@GetMapping("/getAllFeeSchedule")
	public Object getAllFeeSchedule() {
		List<FeeSchecule> list = fdao.getAllFeeSchecule();
		return list.size() == 0 ? "No FeeSchedule exists" : list;
	}
	
	@DeleteMapping("/deleteFeeSchedule")
	public String deleteFeeSchedule(@RequestBody FeeSchecule fs) {
		
		return fdao.deleteFeeSchecule(fs.getFid()) == true ? "FeeSchedule Data Deleted" : "Some Error Occrued : FeeSchecule does not exist";
	}
	
	@PutMapping("/updateFeeSchedule")
	public String updateFeeSchedule(@RequestBody FeeSchecule fs) {
		
		return fdao.updateFeeSchecule(fs) == true ? "FeeSchedule Data Updated" : "Some Error Occrued : FeeSchecule does not exist";
	}
	
	
}
