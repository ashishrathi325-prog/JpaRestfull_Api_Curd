package com.ashish.service;

import java.util.List;
import java.util.Optional;

import com.ashish.entity.Customer;

public interface ICustomerService
{
	Customer add(Customer customer);
	List get();
	Optional get(Long id);
	void delete (Long id);
	
}
