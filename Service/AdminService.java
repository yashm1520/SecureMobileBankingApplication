package com.banking.SecureMobileBankingApplication.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.banking.SecureMobileBankingApplication.Dto.AdminDto;
import com.banking.SecureMobileBankingApplication.Dto.UserDto;
import com.banking.SecureMobileBankingApplication.Entity.Account;
import com.banking.SecureMobileBankingApplication.Entity.Role;
import com.banking.SecureMobileBankingApplication.Entity.User;
import com.banking.SecureMobileBankingApplication.Exception.UserNotFoundException;
import com.banking.SecureMobileBankingApplication.Repository.AccountRepository;
import com.banking.SecureMobileBankingApplication.Repository.RoleRepository;
import com.banking.SecureMobileBankingApplication.Repository.UserRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class AdminService {


	@Autowired
	UserRepository userRepository;
	@Autowired
	RoleRepository roleRepository;
	@Autowired
	UserService userService;
	
	@Autowired
	AccountRepository accountRepository;
	
	
	
	public String createAdminUser(AdminDto adminDto) {
		User user=new User();
		user.setName(adminDto.getName());
		user.setAddress(adminDto.getAddress());
		user.setIdentityProof(adminDto.getIdentityProof());
		user.setUsername(adminDto.getUsername());
		user.setPassword(adminDto.getPassword());
	
		
	    Role role=roleRepository.findRoleByRoleName("ADMIN");
		  
		user.setRoles(role);
		userRepository.save(user);
	   return "Admin User Created Succesfully";
		
	}
	public List<UserDto> getAllUser() {
		List<User> user=userRepository.findAll();
		
		List<UserDto> userDtoList=new ArrayList<>();
		
		for(int i=0;i<user.size();i++) {

			UserDto userDto=new UserDto();
			userDto.setAddress(user.get(i).getAddress());
			userDto.setIdentityProof(user.get(i).getIdentityProof());
			userDto.setName(user.get(i).getName());
			userDto.setNumber(user.get(i).getNumber());
			userDtoList.add(userDto);
			
			
			
		}
		return userDtoList;
	}
	public UserDto userByUserName(String user) throws UserNotFoundException{
		return userService.findByUserName(user);
		
	}
	public String deleteByUserId(long userId) {
		try {
		User user=userRepository.getById(userId);
		}catch(Exception e) {
		
	      throw new RuntimeException("User Not Found");
		
		}
		userRepository.deleteUserByUserId(userId);
		
		return "User Deleted Succesfully";
	}
	
	public void deactivateAccount(long userId,long accountId) {
		
		Account account=accountRepository.findAccountByAccountId(accountId);
		       account.setStatus("INACTIVE");
		       accountRepository.save(account);
		       
		
	}
	public List<Account> fetchAllActiveAccount() {
		return accountRepository.findAllAdminActiveAccount();
	}
	public List<Account> fetchAllInActiveAccount() {
		return accountRepository.findAllAdminInActiveAccount();
	}
	
	public List<Account> findAllAccountByAccountType(String accountType) {
		return accountRepository.findAllAccountByAccountType(accountType);
	}
	public List<Account> findAllAccountByBranchType(String branch) {
		return accountRepository.findAllAccountByBranchType(branch);
	}
	
	
	
}
