package com.projectOne.projectOne.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info; 
import io.swagger.v3.oas.models.info.License;

@Configuration
public class SwaggerConfig {
	
	@Bean
	public OpenAPI openAPI(@Value("${application.name}") String appName)
	{
		return new OpenAPI()
				.info(new Info()
						.description("My Description")
						.license(new License().url("https:start.spring.io"))
						.summary("My Summary")
						.title(appName)
						.version("3.5.5"));
	}

}
