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
import com.cigna.service.entity.Hospital;
import com.cigna.service.repository.CustomerDAO;
import com.cigna.service.repository.HospitalDAO;

@RestController
public class HospitalController {

	@Autowired
	HospitalDAO hdao;
	
	
	@PostMapping(value = "/addHospital")
	public Object addHospital(@RequestBody Hospital h) {
		return hdao.addHospital(h) == true ? "Hospital Data inserted" : "Some Error Occured";
	}
	
	@GetMapping("/getHospitalById")
	public Object getHospitalById(@RequestParam long hid) {
		Hospital h = hdao.getHospitalbyId(hid);
		return h==null ? "No Hospital exists : "+hid : h;
	}
	
	@GetMapping("/getAllHospital")
	public Object getAllHospital() {
		List<Hospital> list = hdao.getAllHospital();
		return list.size() == 0 ? "No Hospital exists" : list;
	}
	
	@DeleteMapping("/deleteHospital")
	public String deleteHospital(@RequestBody Hospital h) {
		
		return hdao.deleteHospital(h.getHid()) == true ? "Hospital Data Deleted" : "Some Error Occrued : Hospital does not exist";
	}
	
	@PutMapping("/updateHospital")
	public String updateHospital(@RequestBody Hospital h) {
		
		return hdao.updateHospital(h) == true ? "Hospital Data Updated" : "Some Error Occrued : Hospital does not exist";
	}
	
	
}
