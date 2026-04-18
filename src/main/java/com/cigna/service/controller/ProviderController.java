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
import com.cigna.service.entity.Provider;
import com.cigna.service.repository.CustomerDAO;
import com.cigna.service.repository.ProviderDAO;

@RestController
public class ProviderController {

	@Autowired
	ProviderDAO pdao;
	
	
	@PostMapping(value = "/addProvider")
	public Object addProvider(@RequestBody Provider p) {
		return pdao.addProvider(p) == true ? "Provider Data inserted" : "Some Error Occured";
	}
	
	@GetMapping("/getProviderById")
	public Object getProviderById(@RequestParam long pid) {
		Provider p = pdao.getProviderbyId(pid);
		return p==null ? "No Provider exists : "+pid : p;
	}
	
	@GetMapping("/getAllProvider")
	public Object getAllProvider() {
		List<Provider> list = pdao.getAllProvider();
		return list.size() == 0 ? "No Provider exists" : list;
	}
	
	@DeleteMapping("/deleteProvider")
	public String deleteProvider(@RequestBody Provider p) {
		
		return pdao.deleteProvider(p.getPid()) == true ? "Provider Data Deleted" : "Some Error Occrued : Provider does not exist";
	}
	
	@PutMapping("/updateProvider")
	public String updateProvider(@RequestBody Provider p) {
		
		return pdao.updateProvider(p) == true ? "Provider Data Updated" : "Some Error Occrued : Provider does not exist";
	}
	
	
}
