package com.banking.SecureMobileBankingApplication.Entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class Nominee {

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	long id;

	
	@Column
	 String name;
		
	@Column
    String relation;
	
   
    
	@Column
    String gender;
	@Column
    int age;
	
	
	
	
	
	
}
