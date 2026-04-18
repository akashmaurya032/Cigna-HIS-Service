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
import com.cigna.service.repository.CustomerDAO;

@RestController
public class CustomerController {

	@Autowired
	CustomerDAO cdao;
	
	
	@PostMapping(value = "/addCustomer")
	public Object addCustomer(@RequestBody Customer c) {
		return cdao.addCustomer(c) == true ? "Customer Data inserted" : "Some Error Occured";
	}
	
	@GetMapping("/getCustomerById")
	public Object getCustomerById(@RequestParam long cid) {
		Customer c = cdao.getCustomerbyId(cid);
		return c==null ? "No Customer exists : "+cid : c;
	}
	
	@GetMapping("/getAllCustomer")
	public Object getAllCustomer() {
		List<Customer> list = cdao.getAllCustomer();
		return list.size() == 0 ? "No Customer exists" : list;
	}
	
	@DeleteMapping("/deleteCustomer")
	public String deleteCustomer(@RequestBody Customer c) {
		
		return cdao.deleteCustomer(c.getCid()) == true ? "Customer Data Deleted" : "Some Error Occrued : Customer does not exist";
	}
	
	@PutMapping("/updateCustomer")
	public String updateCustomer(@RequestBody Customer c) {
		
		return cdao.updateCustomer(c) == true ? "Customer Data Updated" : "Some Error Occrued : Customer does not exist";
	}
	
	@PostMapping("/authenticateCustomerEmail")
	public String authenticateCustomerEmail(@RequestBody Customer c1) {
		
		Customer c = cdao.getCustomerbyId(c1.getCid());
		if(c==null)
			return "No Customer exists : " + c1.getCid(); 
		return cdao.authenticateCustomerEmail(c) == true ? "Customer Email Authenticated" : "Some Error Occrued";
	}
	
	
	
	
	
}
