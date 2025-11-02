package com.banking.SecureMobileBankingApplication.SecurityConfig;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import com.banking.SecureMobileBankingApplication.Service.CustomUserDetailsService;


@Configuration
public class SecurityConfig {
	private static final Logger log = LoggerFactory.getLogger(SecurityConfig.class);
	 private final JwtAuthFilter jwtAuthFilter;
	 
	 
	 @Autowired
	 CustomUserDetailsService customUserDetailService;

	    public SecurityConfig(JwtAuthFilter jwtAuthFilter) {
	        this.jwtAuthFilter = jwtAuthFilter;
	    }
	    
	    @Bean
	    public AuthenticationManager authenticationManager(HttpSecurity http, PasswordEncoder encoder)
	            throws Exception {
	        return http.getSharedObject(AuthenticationManagerBuilder.class)
	                .userDetailsService(customUserDetailService)
	                .passwordEncoder(encoder)
	                .and()
	                .build();
	    }
	 @Bean
	    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
		 log.info("yash123456 "+http.toString());
	        http
	            .csrf().disable()
	            .authorizeHttpRequests(auth -> auth
	            .requestMatchers("/Auth/login").permitAll()
	            .requestMatchers("/Auth/Register").permitAll()
	            .requestMatchers("/admin/add").permitAll()
	            .anyRequest().authenticated()
	                )
	            .sessionManagement().sessionCreationPolicy(SessionCreationPolicy.STATELESS)
               .and()
               .addFilterBefore(jwtAuthFilter, UsernamePasswordAuthenticationFilter.class); // Enables basic authentication

	        return http.build();
	    }

//	    @Bean
//	    public UserDetailsService users(PasswordEncoder passwordEncoder) {
//	        UserDetails user1 = User.builder()
//	            .username("user")
//	            .password(passwordEncoder.encode("12345678"))
//	            .roles("USER")
//	            .build();
//	        UserDetails user2 = User.builder()
//		            .username("admin")
//		            .password(passwordEncoder.encode("18"))
//		            .roles("ADMIN")
//		            .build();
//	        return new InMemoryUserDetailsManager(user1,user2);
//	    }

	    @Bean
	    public PasswordEncoder passwordEncoder() {
	        return new BCryptPasswordEncoder();
	    }
}
