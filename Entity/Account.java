package com.banking.SecureMobileBankingApplication.Entity;

import java.util.Date;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Account {
    
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	long id;
	
	@Enumerated(EnumType.STRING)
	AccountType accountType; 
	
	@Column
	String status;
	
	@Column
	double balance;
	@Column
	float interestRate;
	
	@Enumerated(EnumType.STRING)
	Branch branch; 
	
	@Column
	String proof;
	
	@Column
	Date openingDate;
	@Column
	long accountNumber;
	
	@OneToOne(cascade = CascadeType.ALL)
	Nominee nominee;
	
	
	@OneToOne(cascade = CascadeType.ALL)
	Card card;
	@JsonBackReference
	@ManyToOne
	 @JoinColumn(name="user_id")
	User user;
	
	
	
	
	
}
