package com.nt.classloader;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import com.nt.entity.AppUser;
import com.nt.repository.AppUserRepository;
@Component
public class DataLoader implements CommandLineRunner {
	@Autowired
	private AppUserRepository repo;
	@Autowired
	private PasswordEncoder encoder;

	@Override
	public void run(String... args) throws Exception {
		// TODO Auto-generated method stub
		//repo.save(AppUser.builder);

        repo.save(AppUser.builder()
                .username1("user")
                .password1(encoder.encode("user123"))
                .role1("ROLE_USER")
                .build());
		

        repo.save(AppUser.builder()
                .username1("user")
                .password1(encoder.encode("user123"))
                .role1("ROLE_USER")
                .build());
		
		
		
		
		
	}
	
	
	
	
	 

}
