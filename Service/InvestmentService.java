package com.banking.SecureMobileBankingApplication.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.banking.SecureMobileBankingApplication.Dto.InvestTypeDto;
import com.banking.SecureMobileBankingApplication.Entity.Account;
import com.banking.SecureMobileBankingApplication.Entity.Investment;
import com.banking.SecureMobileBankingApplication.Entity.User;
import com.banking.SecureMobileBankingApplication.Repository.AccountRepository;
import com.banking.SecureMobileBankingApplication.Repository.InvestmentRepository;
import com.banking.SecureMobileBankingApplication.Repository.UserRepository;

@Service
public class InvestmentService {

	@Autowired
	InvestmentRepository investmentsRepository;
	
	@Autowired
	AccountRepository accountRepository;
	
	@Autowired
	UserRepository userRepository;
	
	public String CreateInvestMent(long accountId,InvestTypeDto investmentDto) {
		Account account=accountRepository.getById(accountId);
		
		User user=account.getUser();
		
		
		
		if(account.getBalance()<investmentDto.getAmount()) {
			throw new RuntimeException("Amount is grater then Account Balance");
		}
		Investment investment=new Investment();
		
		investment.setAmount(investmentDto.getAmount());
		investment.setDuration(investmentDto.getDuration());
		investment.setInvestmentType(investmentDto.getInvestmentType());
		
		investment.setUser(user);
		user.getInvestmentList().add(investment);
		
		userRepository.save(user);
		
		return "Succesfully Invested";
		
		
	}
	
	
	
}
