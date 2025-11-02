package com.banking.SecureMobileBankingApplication.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.banking.SecureMobileBankingApplication.Dto.JwtRequestDto;
import com.banking.SecureMobileBankingApplication.Dto.JwtResponseDto;
import com.banking.SecureMobileBankingApplication.Dto.UserDto;
import com.banking.SecureMobileBankingApplication.Service.LoginService;
import com.banking.SecureMobileBankingApplication.Service.UserService;

import lombok.Data;


@RestController
@RequestMapping("/Auth")
@Data
public class LoginController {

	@Autowired
	LoginService loginService;
	
	
	
	@PostMapping("/login")
	public ResponseEntity<?> login(@RequestBody JwtRequestDto jwtRequestDto) {
		
	String jwtToken=loginService.Authenticator(jwtRequestDto);
		return ResponseEntity.ok(jwtToken); 
		
		
	}
	@PostMapping("/Register")
	public ResponseEntity<?> RegisterUser(@RequestBody UserDto userDto) throws Exception  {
		
		return loginService.registerUser(userDto);
		
	}
	
	
	
	
	
}
