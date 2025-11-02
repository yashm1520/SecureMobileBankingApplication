package com.banking.SecureMobileBankingApplication.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.banking.SecureMobileBankingApplication.Dto.UserDto;
import com.banking.SecureMobileBankingApplication.Entity.User;
import com.banking.SecureMobileBankingApplication.Exception.UserNotFoundException;
import com.banking.SecureMobileBankingApplication.Repository.UserRepository;
import com.banking.SecureMobileBankingApplication.Service.UserService;
@RestController
@RequestMapping("/user")
public class UserController {

	@Autowired
	UserService userService;
	
	@GetMapping( "/get/{username}")
	public UserDto findByUserName(@PathVariable String username) throws UserNotFoundException {
		return userService.findByUserName(username);
	}
	@GetMapping("/get/id/{id}")
	public UserDto findUserById(@PathVariable int id) throws UserNotFoundException {
		return userService.findUserById(id);
	}
	
	
}
