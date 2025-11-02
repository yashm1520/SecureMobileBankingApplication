package com.banking.SecureMobileBankingApplication.Dto;

import com.banking.SecureMobileBankingApplication.Entity.InvestmentType;

import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.Data;

@Data
public class InvestTypeDto {
	
	@Enumerated(EnumType.STRING)
	 InvestmentType investmentType;

      double amount;

     String duration;

	

}
