package com.banking.SecureMobileBankingApplication.Controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.banking.SecureMobileBankingApplication.Dto.InvestTypeDto;
import com.banking.SecureMobileBankingApplication.Service.InvestmentService;

@RestController
@RequestMapping("Investment")
public class UserInvestmentController {

	@Autowired
InvestmentService investmentService;
	
@PostMapping("/CreateInvest/{accountId}")
public void CreateInvestMent(@PathVariable long accountId,@RequestBody InvestTypeDto investTypeDto) {
	
	investmentService.CreateInvestMent(accountId, investTypeDto);
	
	
}
	
	
	
}
