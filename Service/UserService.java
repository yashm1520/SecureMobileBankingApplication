package com.banking.SecureMobileBankingApplication.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.banking.SecureMobileBankingApplication.Dto.UserDto;
import com.banking.SecureMobileBankingApplication.Entity.Account;
import com.banking.SecureMobileBankingApplication.Entity.User;
import com.banking.SecureMobileBankingApplication.Exception.UserNotFoundException;
import com.banking.SecureMobileBankingApplication.Repository.AccountRepository;
import com.banking.SecureMobileBankingApplication.Repository.UserRepository;

import lombok.Data;

@Service
@Data
public class UserService {

	
	
	@Autowired 
	UserRepository userRepository;
	
	
	@Autowired
	AccountRepository accountRepository;
	
	public UserDto findByUserName(String userName) {
		User user=userRepository.findByUsername(userName);
//		if(user==null) {
//			throw new UserNotFoundException("User Not Found for username "+ userName);
//		}
		UserDto userDto=new UserDto();
		userDto.setAddress(user.getAddress());
		userDto.setIdentityProof(user.getIdentityProof());
		userDto.setName(user.getName());
		userDto.setNumber(user.getNumber());
		userDto.setUsername(user.getUsername());
		
		
		return userDto;
	}
	public UserDto findUserById(long id) throws UserNotFoundException {
		
		if(userRepository.getById(id)==null) {
			throw new UserNotFoundException("User Not Found for Id "+ id);
		}
		User user=userRepository.getById(id);
		UserDto userDto=new UserDto();
		userDto.setAddress(user.getAddress());
		userDto.setIdentityProof(user.getIdentityProof());
		userDto.setName(user.getName());
		userDto.setNumber(user.getNumber());
		userDto.setUsername(user.getUsername());
	
		
		
		return userDto;
		             
	}
	

	
	
}
