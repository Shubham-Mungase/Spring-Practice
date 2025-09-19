package com.steno.service;

import java.time.LocalDate;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.steno.entity.Aadhaar;
import com.steno.entity.Citizen;
import com.steno.repo.CitizenRepo;

@Service
public class CitizenService {
	
	@Autowired
	private CitizenRepo citizenRepo;
	
	
	public void insertCitizen()
	{
		Citizen citizen=new Citizen();
		citizen.setCitizenName("Shubham");
		citizen.setDob(LocalDate.now());
		
		Aadhaar aadhaar=new Aadhaar();
		
		aadhaar.setAdharNumber("1234-5678-9012");
		
		citizen.setAadhaar(aadhaar);
		aadhaar.setCitizen(citizen);
		
		
		citizenRepo.save(citizen);
		
		System.out.println("Record is inserted");
		
	}

}
