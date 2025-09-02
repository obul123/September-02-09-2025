package com.projectOne.projectOne.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import com.projectOne.projectOne.filters.FilterPage;
import com.projectOne.projectOne.security.UserDetailsServiceClass;

@Configuration
public class SecurityConfig {
	
	private final UserDetailsServiceClass userDetailsServiceClass ;
	private final PassWordEncoderConfig passWordEncoderConfig;
	private final FilterPage filterPage;
	
	private static final String[] SWAGGER_WHITELIST = {
            "/v3/api-docs/**",
            "/swagger-ui/**",
            "/swagger-resources/**",
            "/webjars/**",
            "/userManagement/**"
    };
	
	public SecurityConfig(UserDetailsServiceClass userDetailsServiceClass, PassWordEncoderConfig passWordEncoderConfig, FilterPage filterPage) {
		this.userDetailsServiceClass = userDetailsServiceClass;
		this.passWordEncoderConfig = passWordEncoderConfig;
		this.filterPage = filterPage;
	}

	@Bean
	public SecurityFilterChain securityFilterChain(HttpSecurity httpSecurity) throws Exception
	{
		return httpSecurity.csrf(sec -> sec.disable())
				.authorizeHttpRequests(registry -> {
					registry.requestMatchers(SWAGGER_WHITELIST).permitAll();
					registry.requestMatchers("/department/**").hasRole("ADMIN");
					registry.requestMatchers("/whether/**","/employee/**").hasAnyRole("USER","ADMIN");
					registry.anyRequest().authenticated();
				})
				//.httpBasic(Customizer.withDefaults()) // to enable default login page
				.addFilterBefore(filterPage, UsernamePasswordAuthenticationFilter.class).build();
				// .formLogin(formLogin -> formLogin.permitAll()).build(); // to permit all logins
	}
	
	@Bean
	public UserDetailsService userDetails()
	{
		return userDetailsServiceClass;
	}
	
	@Bean
	public PasswordEncoder passwordEncoder()
	{
		return passWordEncoderConfig;
	}
	
	@Bean
	public AuthenticationManager authenticationManager(HttpSecurity security) throws Exception
	{
		AuthenticationManagerBuilder builder = security.getSharedObject(AuthenticationManagerBuilder.class);
		builder.userDetailsService(userDetailsServiceClass)
		       .passwordEncoder(passWordEncoderConfig);
		
		return builder.build();
	}
	

}
