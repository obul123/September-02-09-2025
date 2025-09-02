package com.projectOne.projectOne.security;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Component;

import com.projectOne.projectOne.entities.User9001;
import com.projectOne.projectOne.exceptions.NotFoundException;
import com.projectOne.projectOne.services.MainService;

@Component
public class UserDetailsServiceClass implements UserDetailsService{

	private final MainService mainService;

	public UserDetailsServiceClass(MainService mainService) {
		this.mainService = mainService;
	}
	
	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		
		User9001 user9001 = mainService.fetchUser(username);
		if(user9001==null)
			throw new NotFoundException("User not found with username : "+username);
		
		UserDetails details = User.builder()
								.username(username)
								.password(user9001.getPassword())
								.roles(getRoles(user9001.getRoles()))
								.build();
		
		return details;
	}

	private String[] getRoles(String roles) {
		return roles.split(",");
	}

}
