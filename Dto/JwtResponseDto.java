package com.banking.SecureMobileBankingApplication.Dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data

public class JwtResponseDto {

	

	String jwtToken;
	
	public JwtResponseDto(String jwtToken) {
		super();
		this.jwtToken = jwtToken;
	}
	
	
}
