package com.banking.SecureMobileBankingApplication.Dto;

import com.banking.SecureMobileBankingApplication.Entity.Account;
import com.banking.SecureMobileBankingApplication.Entity.AccountType;
import com.banking.SecureMobileBankingApplication.Entity.Branch;
import com.banking.SecureMobileBankingApplication.Entity.Card;

import jakarta.persistence.CascadeType;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.OneToOne;
import lombok.Data;


@Data
public class AccountDto {
	  String name;

     String username;

     String password;

     String address;

     long accountNumber;
     
     
     @Enumerated(EnumType.STRING)
 	AccountType accountType; 
     
     @Enumerated(EnumType.STRING)
 	Branch branch; 
     
	String identityProof;
	
	double balance;
	
  String status;
	
  
	
	
}
