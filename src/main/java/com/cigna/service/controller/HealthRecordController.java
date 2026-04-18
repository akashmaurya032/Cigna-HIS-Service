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
import com.cigna.service.entity.HealthLocker;
import com.cigna.service.entity.HealthRecord;
import com.cigna.service.model.User3;
import com.cigna.service.repository.CustomerDAO;
import com.cigna.service.repository.HealthLockerDAO;
import com.cigna.service.repository.HealthRecordDAO;

@RestController
public class HealthRecordController {

	@Autowired
	HealthRecordDAO hdao;
	
	@Autowired
	HealthLockerDAO hldao;
	
	
	@PostMapping(value = "/createOrUpdateHealthRecord")
	public Object createOrUpdateHealthRecord(@RequestBody User3 user) {
		if(hldao.getHealthLockerbyId(user.getHlid())==null)
			return "No Health Locker exists : "+user.getHlid();
		
		return hdao.createOrUpdateHealthRecord(user.getHr(), user.getHlid()) == true ? "HealthRecord Data inserted" : "Some Error Occured";
	}
	
	@GetMapping("/getHealthRecordById")
	public Object getHealthRecordById(@RequestParam long hid) {
		HealthRecord hr = hdao.getHealthRecordbyId(hid);
		return hr==null ? "No HealthRecord exists : "+hid : hr;
	}
	
	@GetMapping("/getAllHealthRecord")
	public Object getAllHealthRecord() {
		List<HealthRecord> list = hdao.getAllHealthRecord();
		return list.size() == 0 ? "No HealthRecord exists" : list;
	}
	
	@DeleteMapping("/deleteHealthRecord")
	public String deleteHealthRecord(@RequestBody HealthRecord h) {
		
		return hdao.deleteHealthRecord(h.getHid()) == true ? "HealthRecord Data Deleted" : "Some Error Occrued : HealthRecord does not exist";
	}
	
	
	
}
