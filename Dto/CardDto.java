package com.banking.SecureMobileBankingApplication.Dto;

import com.banking.SecureMobileBankingApplication.Entity.CardType;

import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.Data;

@Data
public class CardDto {
	
	long cardNumber;

    String cardHolderName;
    
    @Enumerated(EnumType.STRING)
    CardType cardType;

    long pin;

	
    
    
}
