package com.steno.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.steno.entity.Profile;
import com.steno.entity.User;
import com.steno.repo.UserRepo;

@Service
public class UserService {
	
	@Autowired
	private UserRepo userRepo;

	
	public void insertUser()
	{
		User user =new User();
		Profile profile=new Profile();
		user.setUserName("Shrikant");
		user.setEmail("shrikant@gmail.com");
		
		profile.setBio("i am lawer");
		profile.setPhno(88888888888l);
		profile.setUser(user);
		user.setProfile(profile);
		
		
		userRepo.save(user);
		
		System.out.println("Record is saved");
		
		
		
	}
	
	

}
