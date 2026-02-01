package com.ashish.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ashish.entity.Customer;
import com.ashish.repository.ICustomerRepo;
@Service
public  class CustomerServiceImpl implements ICustomerService 
{
	@Autowired
 ICustomerRepo customerRepo;
 public Customer add(Customer customer) 
 {
	 return customerRepo.save(customer);
 }
 public List get()
 {
	 return customerRepo.findAll();
 }
  public Optional get(Long id)
  {
	  return customerRepo.findById(id);
  }
  public void delete( Long id)
  {
	  if(get(id).isPresent()) 
  {
		  customerRepo.delete ((Customer) get(id).get());
  }
  }
	
}
