package com.ashish.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ashish.entity.Customer;
import com.ashish.service.ICustomerService;
import java.util.*;
@RestController
@RequestMapping("/api")
public class CustomerController 
{  
	@Autowired
   ICustomerService customerService;
	@GetMapping("/customers")
	public ResponseEntity getAllCustomers() 
	{
	
		try
		{
			List<Customer>list=customerService.get();
			if(list.isEmpty()||list.size()==0)
			{
				return new ResponseEntity<>(HttpStatus.NO_CONTENT);
			}
			return new ResponseEntity<>(list,HttpStatus.OK);
		}
		catch(Exception e) 
		{
			return new ResponseEntity<>( HttpStatus.INTERNAL_SERVER_ERROR);
			
		}
}
	@PostMapping("/customers")
	public ResponseEntity<Customer> saveCustomer(@RequestBody Customer customer)
	{
		try 
		{
		  return new ResponseEntity<Customer>(customerService.add(customer),HttpStatus.CREATED);	
		}
		catch(Exception e)
		{
			return new ResponseEntity<Customer>(HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}
	@PutMapping("/customers")
	public ResponseEntity<Customer> updateCustomer(@RequestBody Customer customer)
	{
		try 
		{
			return new ResponseEntity<>(customerService.add(customer),HttpStatus.OK);
			
		}
		catch(Exception e)
		{
			return new ResponseEntity<Customer>(HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}
	@DeleteMapping("/customers/{id}")
	public ResponseEntity<HttpStatus> deleteCustomer(@PathVariable Long id)
	{
		try
		{
			customerService.delete(id);
			return new ResponseEntity<>(HttpStatus.NO_CONTENT);
		}
		catch(Exception e)
		{
			return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
			
		}
	}
    
}
