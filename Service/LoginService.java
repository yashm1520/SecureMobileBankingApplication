package com.banking.SecureMobileBankingApplication.Service;


import java.util.List;

import org.apache.tomcat.util.net.openssl.ciphers.Authentication;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.banking.SecureMobileBankingApplication.Dto.JwtRequestDto;
import com.banking.SecureMobileBankingApplication.Dto.JwtResponseDto;
import com.banking.SecureMobileBankingApplication.Dto.UserDto;
import com.banking.SecureMobileBankingApplication.Entity.Account;
import com.banking.SecureMobileBankingApplication.Entity.Investment;
import com.banking.SecureMobileBankingApplication.Entity.Role;
import com.banking.SecureMobileBankingApplication.Entity.User;
import com.banking.SecureMobileBankingApplication.Exception.UserAlreadyExistsException;
import com.banking.SecureMobileBankingApplication.Exception.UserNotFoundException;
import com.banking.SecureMobileBankingApplication.Repository.AccountRepository;
import com.banking.SecureMobileBankingApplication.Repository.RoleRepository;
import com.banking.SecureMobileBankingApplication.Repository.UserRepository;
import com.banking.SecureMobileBankingApplication.SecurityConfig.JwtUtil;

import ch.qos.logback.core.subst.Token;

@Service
public class LoginService {
	private static final Logger log = LoggerFactory.getLogger(JwtUtil.class);
	@Autowired
	UserService userService;
	
	@Autowired
    UserRepository userRepository;
	
	@Autowired
	AccountRepository accountRepository;
	
	@Autowired
	RoleRepository roleRepsiotory;
	
	
	
	@Autowired
	JwtUtil jwtUtil;
	
	@Autowired
	AuthenticationManager authenticationManager;
	
	@Autowired
	PasswordEncoder passwordEncoder;
	
	
	

	
	public String Authenticator(JwtRequestDto RequestDto) {
		  try {
		        org.springframework.security.core.Authentication auth = authenticationManager.authenticate(
		            new UsernamePasswordAuthenticationToken(
		            		RequestDto.getUsername(), RequestDto.getPassword()));
               log.info("auth   "+auth.toString());
		        // Authentication successful
		        User user = userRepository.findByUsername(RequestDto.getUsername());
		        
		        Role role=userRepository.findRoleByuserId(user.getId());
		        String rolesName = role.getRoleName();

		        String token = jwtUtil.generateToken(user.getUsername(), role.getRoleName());
		        return token;

		    } catch (AuthenticationException e) {
		        throw new RuntimeException("Invalid credentials", e);
		    }
	
	}
	public ResponseEntity<?> registerUser(UserDto userDto) throws UserAlreadyExistsException  {
		
		if (userService.findByUserName(userDto.getUsername()) != null) {
		    throw new UserAlreadyExistsException("Username already exists: " + userDto.getUsername());
		}
	
		User user=new User();
		user.setUsername(userDto.getUsername());
		user.setName(userDto.getName());
		user.setPassword(passwordEncoder.encode(userDto.getPassword()));
//		user.setAccountList(userDto.getAccountList());
		user.setIdentityProof(userDto.getIdentityProof());
		user.setAddress(userDto.getAddress());
		
		
		
		Role role=roleRepsiotory.findRoleByRoleName(userDto.getRoleName());
		user.setRoles(role);
		user.setNumber(userDto.getNumber());

//		user.setInvestmentList(userDto.getInvestmentList());
//		user.setUsername(userDto.getUsername());
//		 if (userDto.getAccountList() != null) {
//			 
//		        for (Account account : userDto.getAccountList()) {
//		            account.setUser(user);
//		        }
//		    }
//		 if(userDto.getInvestmentList()!=null) {
//			
//				 for(Investment investment : userDto.getInvestmentList()) {
//					 investment.setUser(user);
//				 
//			 }
//		 }
		
		userRepository.save(user);
		return ResponseEntity.ok("User Registered Succefuly");
	
	}
	
	
	
}
