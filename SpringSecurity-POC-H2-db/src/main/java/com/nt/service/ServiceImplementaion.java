package com.nt.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.AutoConfigureOrder;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.nt.entity.AppUser;
import com.nt.repository.AppUserRepository;

@Service
public class ServiceImplementaion  implements UserDetailsService{
	
	@Autowired
	private AppUserRepository repo;

	//userdetailsservice is a predefined inerface 
	//aehara ggote matra impemnt method loadbysername 
	//userdetails madhya gote interface aau tara implemented class hauchi user
	
	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
	
		AppUser user1=repo.findByUsername1(username)
				
				.orElseThrow(()->new UsernameNotFoundException("user not available"));
		return  new User( user1.getUsername1(),user1.getPassword1(),List.of(new SimpleGrantedAuthority(user1.getRole1())));
				

				
	}
	

}
