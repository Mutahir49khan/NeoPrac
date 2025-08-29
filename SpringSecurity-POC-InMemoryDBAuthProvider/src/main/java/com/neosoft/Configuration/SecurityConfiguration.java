package com.neosoft.Configuration;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@EnableWebSecurity
@Configuration
public class SecurityConfiguration {
	
	//get PasswordEncoder class to call its encode method
	@Bean
	public PasswordEncoder encoding() {
		return new BCryptPasswordEncoder() ;
				
	}
	
	//inMemory Authentication Manager
	//user is a predefined calss which is implementing UserDetails interface 
	
	  @Bean
		public 	InMemoryUserDetailsManager userDetailstoBeStored(PasswordEncoder encoder) {
			var admin=User.withUsername("Mutahir")
					.password(encoder.encode("12345"))
					.roles("Admin")
					.build();
			var user=User.withUsername("Danish")
					.password(encoder.encode("6789"))
					.roles("User")
					.build();
			return  new InMemoryUserDetailsManager(admin,user);
		}
	
	  
	@Bean
	public SecurityFilterChain filterChain(HttpSecurity http) throws Exception{
		
		http.authorizeHttpRequests(auth ->auth.requestMatchers("/admin/**").hasRole("Admin")
				.requestMatchers("/user/**").hasAnyRole("User","Admin").anyRequest().authenticated())
		        .formLogin()
		        .and()
		        .httpBasic();
		return http.build();
		

		
	}
	
	
	
	
	

}
