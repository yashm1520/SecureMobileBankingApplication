
package com.banking.SecureMobileBankingApplication.Entity;

import java.util.Date;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class Card {
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	 Long id;

	  @Column
      long cardNumber;
	  @Column
      String cardHolderName;
	  
	  @Enumerated(EnumType.STRING)
      CardType cardType; 
      
	  @Column
      double dailyLimit;
	  
     @Column
     int cvv;
     
     @Column
     Date allocationDate;
     
     @Column
     Date expiryDate;
     
     @Column
     long pin;
     
     @Column
     String status;
}
