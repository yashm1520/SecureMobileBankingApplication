package com.banking.SecureMobileBankingApplication.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

import com.banking.SecureMobileBankingApplication.Dto.AccountDto;
import com.banking.SecureMobileBankingApplication.Dto.NomineeDto;
import com.banking.SecureMobileBankingApplication.Entity.Account;
import com.banking.SecureMobileBankingApplication.Entity.Branch;
import com.banking.SecureMobileBankingApplication.Entity.Nominee;
import com.banking.SecureMobileBankingApplication.Entity.User;
import com.banking.SecureMobileBankingApplication.Repository.AccountRepository;
import com.banking.SecureMobileBankingApplication.Repository.UserRepository;

@Service
public class AccountService {
	
	@Autowired
	AccountRepository accountRepository;
	
	@Autowired
	UserRepository userRepository;
	
	@Autowired
	UserService userService;
	
	public List<Account> FindAllByAccountNumber(long accountNumber) {
		List<Account> account=accountRepository.findByAccountNumber(accountNumber);
		return account;
	}
	public List<Account> findAllActiveAccount(long accountNumber) {
		List<Account> account=accountRepository.findAllActiveAccount();
		return account;
	}
	
	public List<Account> findAllInActiveAccount(long accountNumber) {
		List<Account> account=accountRepository.findAllInActiveAccount();
		return account;
	}
	public List<Account> findAllByBranch(Branch branch) {
		List<Account> account=accountRepository.findAllByBranch(branch);
		return account;
	}
	public  long findAccountByBalance(long accountnumber) {
		return accountRepository.findAccountByBalance(accountnumber);
				
	}
	public Nominee findNomineeByAccountNumber(long accountNumber) {
		Nominee nominee=accountRepository.findNomineeByAccountNumber(accountNumber);
		return nominee;
	}
	
	public void updateNomineeByAccountId(@RequestBody NomineeDto nomineeDto,Long accountId) {
		Account account=accountRepository.findAccountByAccountId(accountId);
		
		Nominee nominee=account.getNominee();
		nominee.setAge(nomineeDto.getAge());
		nominee.setGender(nominee.getGender());
		nominee.setName(nomineeDto.getName());
		nominee.setRelation(nomineeDto.getRelation());
		account.setNominee(nominee);
		
		accountRepository.save(account);
	}
	
	
	public User fetchUserbyAccountNumber(@Param("accountNumber") Long accountNumber) {
		User user=accountRepository.fetchUserbyAccountNumber(accountNumber);
		user.setAccountList(null);
    	user.setInvestmentList(null);
		return user;
		
	}
	
	
  
    public User fetchUserbyAccountId(@Param("id") Long id) {
    	User user=accountRepository.fetchUserbyAccountId(id);
    	user.setAccountList(null);
    	user.setInvestmentList(null);
    	return user;
    }
    
  
    public Account findAccountByAccountNumber(@RequestParam Long accountNumber) {
    	Account account=accountRepository.findAccountByAccountNumber(accountNumber);
    	account.setUser(null);
		return account;
    }
    
    public void accountCreateByUserId(AccountDto accountDto,long userId) {
    	User user =userRepository.getById(userId);
    	
    	Account account=new Account();
    	account.setAccountNumber(accountDto.getAccountNumber());
    	account.setAccountType(accountDto.getAccountType());
    	account.setBalance(accountDto.getBalance());
    	account.setBranch(accountDto.getBranch());
    	
    	if (user.getAccountList() == null) {
            user.setAccountList(new ArrayList<>());
        }
     account.setStatus(accountDto.getStatus());
      account.setUser(user);
      user.getAccountList().add(account);
      
      userRepository.save(user);
    	
    	
    }

	

}
