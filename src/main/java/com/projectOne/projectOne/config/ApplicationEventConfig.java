package com.projectOne.projectOne.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.event.ApplicationEventMulticaster;
import org.springframework.context.event.SimpleApplicationEventMulticaster;

@Configuration
public class ApplicationEventConfig {
	
	@Bean
	public ApplicationEventMulticaster applicationEventMulticaster()
	{
		SimpleApplicationEventMulticaster multicaster = 
				new SimpleApplicationEventMulticaster();
		multicaster.setErrorHandler(error -> {
			System.out.println("Error is handled "+error.getMessage());
		});
		return multicaster;
	}

}
