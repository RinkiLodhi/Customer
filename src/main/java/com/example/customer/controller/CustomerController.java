package com.example.customer.controller;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.customer.modal.Customer;

@RestController
@RequestMapping("api/v1")
public class CustomerController 
{
//endpoints:
	List<Customer> customers = new ArrayList<>();
	
	@GetMapping("/customers")
	List<Customer> getCustomers()
	{
		return customers;
	}
	
	@PostMapping("/customers")
	String addCustomers(@RequestBody Customer customer)
	{
	      customers.add(customer);
		return "customer added sucessfully!";
	}
	@DeleteMapping("/d/customers/{customerId}")
	String deleteCustomer(@PathVariable int customerId)
	{
		Optional<Customer> cust = customers.stream().filter(c -> c.getCustomerID()== customerId).findFirst();
		if(cust.isPresent())
		{
			customers.remove(cust.getClass());
			return "customer deleted!";		
		}
		else
		{
			return"";
		}
	}
   @PutMapping("/u/customers/{customerId}")
   String updateCustomer(@PathVariable int customerId,@RequestBody Customer newCustomer)
   {
	   int index = customerId-1;
	   Optional<Customer> cust = customers.stream().filter(c -> c.getCustomerID()== customerId).findFirst();
	   if(cust.isPresent())
	   {
		   customers.set(index,newCustomer);
		   return "Customer updated sucessfully.";
	   }
	   else {
		   return "";
	   }
   }
   
   
   
   
   
   
   
   
}
