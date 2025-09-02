package com.projectOne.projectOne.config;

import java.time.Instant;
import java.util.Base64;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;

import javax.crypto.SecretKey;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

@Component
public class JwtConfig {
	
	private static final String SECRET_KEY = "50C60393487CF9096B868244A906DD305A73BBDA5D17768609743A3DD1F57819CC5506A71100C227D7F879811B853B7E347152C09AD3FBD60C0A82172F68AEA5";
	private static final long VALIDITY = TimeUnit.MINUTES.toMillis(5);
	
	public String generateToken(UserDetails details)
	{
		Map<String,String> claims = new HashMap<String, String>();
		claims.put("name", "obulreddy");
		return Jwts.builder()
				.subject(details.getUsername())
				.issuedAt(Date.from(Instant.now()))
				.expiration(Date.from(Instant.now().plusMillis(VALIDITY)))
				.claims(claims)
				.signWith(getSecretKey())
				.compact();
	}

	private SecretKey getSecretKey() {
		byte[] bytes = Base64.getDecoder().decode(SECRET_KEY);
		return Keys.hmacShaKeyFor(bytes);
	}
	
	public String extractUsername(String token)
	{
		Claims claims = Jwts.parser()
			.verifyWith(getSecretKey())
			.build()
			.parseSignedClaims(token)
			.getPayload();
		
		return claims.getSubject();
	}

	public boolean IsValid(String secondTOken) {
		Claims claims = Jwts.parser()
						    .verifyWith(getSecretKey())
						    .build()
						    .parseSignedClaims(secondTOken)
						    .getPayload();
		
		return claims.getExpiration().after(Date.from(Instant.now()));
	}
}
