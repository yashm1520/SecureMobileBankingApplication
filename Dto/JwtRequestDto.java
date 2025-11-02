package com.banking.SecureMobileBankingApplication.Dto;

import java.util.List;

import lombok.Data;

@Data
public class JwtRequestDto {
	String username;
	String password;
	List<String> role;
}
