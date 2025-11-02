package com.banking.SecureMobileBankingApplication.Dto;

import java.util.ArrayList;
import java.util.List;

import com.banking.SecureMobileBankingApplication.Entity.Account;
import com.banking.SecureMobileBankingApplication.Entity.Investment;
import com.banking.SecureMobileBankingApplication.Entity.Role;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;
@Data
public class UserDto {
    @NotBlank(message = "Name is Required")
    String name;
    @Size()
    String username;

    String password;

    String address;

    long number;

     String identityProof;

    
     
     String roleName;

	
     
     
}
