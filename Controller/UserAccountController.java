package com.banking.SecureMobileBankingApplication.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.query.Param;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.banking.SecureMobileBankingApplication.Dto.AccountDto;
import com.banking.SecureMobileBankingApplication.Dto.NomineeDto;
import com.banking.SecureMobileBankingApplication.Entity.Account;
import com.banking.SecureMobileBankingApplication.Entity.Branch;
import com.banking.SecureMobileBankingApplication.Entity.Nominee;
import com.banking.SecureMobileBankingApplication.Entity.User;
import com.banking.SecureMobileBankingApplication.Service.AccountService;

@RestController
@RequestMapping("/account")
public class UserAccountController {

	@Autowired
	AccountService accountService;
	
	//@GetMapping("/all/{userId} (@PathVariable Long userId)")
	
	 @GetMapping("/nominee/{accountNumber}")
	 public Nominee  findNomineeByAccountNumber(@PathVariable long accountNumber) {
		 Nominee nominee=accountService.findNomineeByAccountNumber(accountNumber);
		 return nominee;
		 
	 }
	@GetMapping("/getAll/{accountNumber}")
	 public List<Account> FindAllByAccountNumber(@PathVariable long accountNumber) {
			List<Account> account=accountService.FindAllByAccountNumber(accountNumber);
			return account;
		}
	 @GetMapping("/Active/{accountNumber}")
		public List<Account> findAllActiveAccount(long accountNumber) {
			List<Account> account=accountService.findAllActiveAccount(accountNumber);
			return account;
		}
		@GetMapping("/InActive/{accountNumber}")
		public List<Account> findAllInActiveAccount(long accountNumber) {
			List<Account> account=accountService.findAllInActiveAccount(accountNumber);
			return account;
		}
		@GetMapping("/branch/{branch}")
		public List<Account> findAllByBranch(@ PathVariable Branch branch) {
			List<Account> account=accountService.findAllByBranch(branch);
			return account;
		}
		@GetMapping("/balance/{accountnumber}")
		public  long findAccountByBalance(@PathVariable long accountnumber) {
			return accountService.findAccountByBalance(accountnumber);
		}
		
		@PutMapping("/update/nominee/{accountId}")
		public void updateNomineeByAccountId(@RequestBody NomineeDto nomineeDto,Long accountId) {
			accountService.updateNomineeByAccountId(nomineeDto, accountId);
		}
		
		@GetMapping("/user/{accountNumber}")
		public User fetchUserbyAccountNumber(@PathVariable Long accountNumber) {
			User user=accountService.fetchUserbyAccountNumber(accountNumber);
			
			return user;
			
		}
		
		
	   @GetMapping("/account/{id}")
	    public User fetchUserbyAccountId(@PathVariable Long id) {
	    	User user=accountService.fetchUserbyAccountId(id);
	    	
	    	return user;
	    }
	    
	   @GetMapping("/AccountByNumber/{accountNumber}")
	    public Account findAccountByAccountNumber(@PathVariable Long accountNumber) {
	    	Account account=accountService.findAccountByAccountNumber(accountNumber);
	    
			return account;
	    }
	   
	   @PostMapping("/create/{userId}")
	   public void createAccount(@PathVariable long userId,@RequestBody AccountDto accountDto) {
		   accountService.accountCreateByUserId(accountDto, userId);
	   }
	
}
