package com.example.userAdmin.Userverify.Security;

import java.util.Date;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

import javax.crypto.SecretKey;

import org.springframework.stereotype.Component;

import com.example.userAdmin.Userverify.Entity.Role;
import com.example.userAdmin.Userverify.Entity.Userverify;
import com.example.userAdmin.Userverify.Repository.UserverifyRepository;

import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;

@Component
public class JwtUtility {

	private static final SecretKey secretkey = Keys.secretKeyFor(SignatureAlgorithm.HS512);
	private final long jwtExpirationMs = 86400000;

	private final UserverifyRepository userRepository;

	public JwtUtility(UserverifyRepository userverifyRepository) {
		this.userRepository = userverifyRepository;
	}

	public String generateToken(String username) {

		Userverify user = userRepository.findByUsername(username)
				.orElseThrow(() -> new RuntimeException("User not found: " + username));

		// Extract roles
		Set<String> roles = user.getRoles().stream().map(Role::getName).collect(Collectors.toSet());

		// Build JWT
		return Jwts.builder().setSubject(username).claim("roles", roles).setIssuedAt(new Date())
				.setExpiration(new Date(System.currentTimeMillis() + jwtExpirationMs)).signWith(secretkey).compact();
	}
   //extract name
	public String extractUsername(String token) {
		return Jwts.parserBuilder().setSigningKey(secretkey).build().parseClaimsJws(token).getBody().getSubject();
	}
    //extract role
	public Set<String> extractRole(String token) {
    	String roleString=Jwts.parserBuilder().setSigningKey(secretkey).build().parseClaimsJws(token).getBody().get("roles",String.class);
		return Set.of(roleString);
    }
	//token validation
	public boolean isTokenValid(String token) {
	    try {
	        Jwts.parserBuilder()
	                .setSigningKey(secretkey)
	                .build()
	                .parseClaimsJws(token);
	        return true;
	    } catch (JwtException | IllegalArgumentException e) {
	        return false;
	    }
	}

}
