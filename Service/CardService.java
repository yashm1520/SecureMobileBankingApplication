package com.banking.SecureMobileBankingApplication.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.banking.SecureMobileBankingApplication.Dto.CardDto;
import com.banking.SecureMobileBankingApplication.Entity.Account;
import com.banking.SecureMobileBankingApplication.Entity.Card;
import com.banking.SecureMobileBankingApplication.Repository.AccountRepository;
import com.banking.SecureMobileBankingApplication.Repository.CardRepository;

@Service
public class CardService {
	
	@Autowired
	CardRepository cardRepository;
	
	@Autowired
	AccountService accountService;
	
	@Autowired
	AccountRepository accountRepository;
	
	public CardDto findByCardNumber(long number) {
		Card card=cardRepository.findByCardNumber(number);
		CardDto cardDto=new CardDto();
		cardDto.setCardNumber(card.getCardNumber());
		cardDto.setCardHolderName(card.getCardHolderName());
		cardDto.setCardType(card.getCardType());
		
		return cardDto;
	}
	public String BlockingCard(long accountNumber,long cardNumber) {
		Account account=accountService.findAccountByAccountNumber(accountNumber);
		
		Card card =account.getCard();
		if(card.getCardNumber()!=cardNumber) {
			throw new RuntimeException("Card Not Not Found for This account Number");
		}
		card.setStatus("Block");
		cardRepository.save(card);
		
		return "Card is Successfully Blocked";
		
	}
	
	public String applyCard(long accountNumber,CardDto cardDto) {
		Account account=accountService.findAccountByAccountNumber(accountNumber);
		Card card=account.getCard();
		if(card!=null) {
			throw new RuntimeException("Already Exist Card for this Account Number");
		}
		Card newCard=new Card();
		newCard.setCardNumber(cardDto.getCardNumber());
		newCard.setCardHolderName(cardDto.getCardHolderName());
		newCard.setCardType(cardDto.getCardType());
		newCard.setCvv((int)(Math.random() * 900) + 100);
		newCard.setPin(cardDto.getPin());
		
		account.setCard(newCard);
		
		accountRepository.save(account);
		
		return "Successfully apply for Card";
		
	}
	
	

}
