package com.tcs.service;

import java.util.List;

import com.tcs.entity.Laptop;
import com.tcs.exception.LaptopNotFound;

public interface LaptopService {
   
	   Laptop addLaptop(Laptop laptop);
	   Laptop getLaptopById( Integer id) throws LaptopNotFound;
	   List<Laptop> getAllLaptop();
	   Laptop updateLaptopDetails(Integer id, Laptop laptop) throws LaptopNotFound;
	   String deleteLaptopById(Integer id) throws LaptopNotFound;
	   
}
