package com.banking.SecureMobileBankingApplication.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.banking.SecureMobileBankingApplication.Entity.Card;

public interface CardRepository extends JpaRepository<Card, Long> {
    @Query("SELECT A FROM Card A WHERE A.cardNumber =:number")
	public Card findByCardNumber(@Param("number") long number);
    
    
	
	
}
