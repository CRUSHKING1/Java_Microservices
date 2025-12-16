package com.tcs.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.tcs.entity.Laptop;
import com.tcs.exception.LaptopNotFound;
import com.tcs.repository.LaptopRepository;



@Service
public class LaptopServiceImpl implements LaptopService {

	@Autowired
	LaptopRepository laprepo;
	
	@Override
	public Laptop addLaptop(Laptop laptop) {
		
		laptop.setAssigned(false);
		return laprepo.save(laptop);
	}

	@Override
	public Laptop getLaptopById(Integer id) throws LaptopNotFound {
	
		return laprepo.findById(id).orElseThrow(()->new LaptopNotFound("Laptop Id Not Found"));
	}

	@Override
	public List<Laptop> getAllLaptop() {
		
		return laprepo.findAll();
	}

	@Override
	public Laptop updateLaptopDetails(Integer id, Laptop laptop) throws LaptopNotFound {
		
		
		Laptop lp = laprepo.findById(id).orElseThrow(()-> new LaptopNotFound("Laptop Id Not Found"));
		lp.setCompanyName(laptop.getCompanyName());
		lp.setManufactureDate(laptop.getManufactureDate());
		lp.setPerformance(laptop.getPerformance());
		return laprepo.save(lp) ;
	}

	@Override
	public String deleteLaptopById(Integer id) throws LaptopNotFound {
		
		Laptop laptop = laprepo.findById(id)
		        .orElseThrow(() -> new LaptopNotFound("Laptop Id Not Found"));
		laprepo.delete(laptop);
         
		return "deleted succesfully";
	}

}
