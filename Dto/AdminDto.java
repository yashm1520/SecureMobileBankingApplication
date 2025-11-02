package com.banking.SecureMobileBankingApplication.Dto;

import java.util.List;


import com.banking.SecureMobileBankingApplication.Entity.Role;

import lombok.Data;

@Data
public class AdminDto {
	 String name;

	    String username;

	    String password;

	    String address;

	    long number;

	     String identityProof;

	     
	     Role role;
	
}
