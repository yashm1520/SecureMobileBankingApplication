package com.banking.SecureMobileBankingApplication.Controller;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.banking.SecureMobileBankingApplication.Dto.AdminDto;
import com.banking.SecureMobileBankingApplication.Dto.UserDto;
import com.banking.SecureMobileBankingApplication.Entity.Account;
import com.banking.SecureMobileBankingApplication.Entity.Role;
import com.banking.SecureMobileBankingApplication.Entity.User;
import com.banking.SecureMobileBankingApplication.Exception.UserNotFoundException;
import com.banking.SecureMobileBankingApplication.Service.AdminService;

@RestController
@RequestMapping("/Admin")
@EnableWebSecurity
public class AdminController {
	@Autowired
	AdminService adminService;
	
	@PostMapping("/add")
	public void createAdminUser(@RequestBody AdminDto adminDto) {
		
		  
		adminService.createAdminUser(adminDto);
				
		
	}
	@PreAuthorize("hasRole('ADMIN')")
	@GetMapping("/getAllUser")
	public List<User> getAllUser() {
		List<User> user= adminService.getAllUser();
		
		
		
		return user;
	}
	@GetMapping("/getUserByName/{username}")
	public UserDto userByUserName(@PathVariable String username) throws UserNotFoundException{
		return adminService.userByUserName(username);
		
	}
	@DeleteMapping("/deleteUser/{userId}")
	public String deleteByUserId(@PathVariable long userId) {
		
		return adminService.deleteByUserId(userId);
	}
	@PutMapping("/deactivate/{userId}/{accountId}")
	public void deactivateAccount(@PathVariable long  userId,@PathVariable long accountId) {
		
		adminService.deactivateAccount(userId, accountId);
		
	}
	@GetMapping("/Account/getActiveAccountsList")
	public List<Account> fetchAllActiveAccount() {
		return adminService.fetchAllActiveAccount();
	}
	@GetMapping("/Account/getInActiveAccountsList")
	public List<Account> fetchAllInActiveAccount() {
		return adminService.fetchAllInActiveAccount();
	}
	@GetMapping("/AccountList/ByAccountType/{accountType}")
	public List<Account> findAllAccountByAccountType(@PathVariable String accountType) {
		return adminService.findAllAccountByAccountType(accountType);
	}
	@GetMapping("/AccountList/ByBranch/{branch}")
	public List<Account> findAllAccountByBranchType(@PathVariable String  branch) {
		return adminService.findAllAccountByBranchType(branch);
	}

}
