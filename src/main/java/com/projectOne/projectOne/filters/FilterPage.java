package com.projectOne.projectOne.filters;

import java.io.IOException;

import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.WebAuthenticationDetails;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import com.projectOne.projectOne.config.JwtConfig;
import com.projectOne.projectOne.security.UserDetailsServiceClass;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class FilterPage extends OncePerRequestFilter{
	
	private final JwtConfig jwtConfig;
	private final UserDetailsServiceClass userDetailsServiceClass;
	
	public FilterPage(JwtConfig jwtConfig, UserDetailsServiceClass userDetailsServiceClass) {
		this.jwtConfig = jwtConfig;
		this.userDetailsServiceClass = userDetailsServiceClass;
	}



	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
			throws ServletException, IOException {
		
		String FirstToken = request.getHeader("Authorization");
		if(FirstToken!=null)
		{
			String SecondTOken = FirstToken.split("Bearer ")[1];
			System.out.println("secondTOken is "+SecondTOken);
			
			String username = jwtConfig.extractUsername(SecondTOken);
			if(username!=null && SecurityContextHolder.getContext().getAuthentication()==null)
			{
				System.out.println("Entering into second if");
				UserDetails userDetails = userDetailsServiceClass.loadUserByUsername(username);
				if (userDetails != null && jwtConfig.IsValid(SecondTOken)) {
					System.out.println("Entering into third if");
					System.out.println("user details are "+userDetails);
					UsernamePasswordAuthenticationToken authenticationToken = new UsernamePasswordAuthenticationToken(
							username, userDetails.getPassword(), userDetails.getAuthorities());
					authenticationToken.setDetails(new WebAuthenticationDetails(request));

					SecurityContextHolder.getContext().setAuthentication(authenticationToken);
				}
			}
		}
		
		filterChain.doFilter(request, response);
		
	}

}
