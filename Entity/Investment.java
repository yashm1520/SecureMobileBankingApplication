package com.banking.SecureMobileBankingApplication.Entity;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.annotation.Generated;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class Investment {
	 @Id
	 @GeneratedValue(strategy = GenerationType.AUTO)
	  long id;
     
	 @Enumerated(EnumType.STRING)
      InvestmentType investmentType;
      
	 @Column
      String risk;
	 @Column
      double amount;
      @Column
      float returns;
      @Column
      String duration;
      @Column
      String companyName;
      @JsonBackReference
     @ManyToOne
     @JoinColumn(name="user_id")
     User user;
}
