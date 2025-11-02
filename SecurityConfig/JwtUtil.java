package com.banking.SecureMobileBankingApplication.SecurityConfig;

import java.security.Key;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.stereotype.Component;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
@Component
public class JwtUtil {
	private static final Logger log = LoggerFactory.getLogger(JwtUtil.class);
    private static final String SECRET_KEY = "your-256-bit-secret-your-256-bit-secret"; // should be at least 256 bits
    private static final long EXPIRATION_TIME = 1000 * 60 * 60; // 1 hour in milliseconds
  
    private Key getSignInKey() {
        return Keys.hmacShaKeyFor(SECRET_KEY.getBytes());
    }

    public String generateToken(String username,String roles) {
    	List<String> roless = List.of(roles);
            String token= Jwts.builder()
            .setSubject(username)
            .claim("roles", roless) 
            .setIssuedAt(new Date(System.currentTimeMillis()))
            .setExpiration(new Date(System.currentTimeMillis() + EXPIRATION_TIME))
            .signWith(getSignInKey(), SignatureAlgorithm.HS256)
            .compact();
            log.info(token);
            return token;
        
    }

    public Claims getClaims(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(getSignInKey())
                .build()
                .parseClaimsJws(token)
                .getBody();
    }

    public boolean isTokenValid(String token) {
        try {
            getClaims(token);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public String extractUsername(String token) {
        return getClaims(token).getSubject();
    }
    public List<SimpleGrantedAuthority> extractAuthorities(String token) {
        Claims claims = getClaims(token);
        List<String> roles = claims.get("roles", List.class);

        return roles == null ? Collections.emptyList() :
        	roles.stream()
            .map(role -> new SimpleGrantedAuthority("ROLE_" + role)) // ← FIXED
            .collect(Collectors.toList());
    }
}
