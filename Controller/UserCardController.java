package com.banking.SecureMobileBankingApplication.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.banking.SecureMobileBankingApplication.Dto.CardDto;
import com.banking.SecureMobileBankingApplication.Service.CardService;

@RestController
@RequestMapping("/Card")
public class UserCardController {
	@Autowired
	CardService cardService;

	@GetMapping("/block/{accountNumber}/{cardNumber}")
	public void blockingCard(@PathVariable long accountNumber,@PathVariable long cardNumber) {
		cardService.BlockingCard(cardNumber, accountNumber);
	}
	@PostMapping("/apply/{accountNumber}")
	public void applyCard(@PathVariable long  accountNumber,@RequestBody CardDto cardDto) {
		cardService.applyCard(accountNumber, cardDto);
	}
	
	
}
