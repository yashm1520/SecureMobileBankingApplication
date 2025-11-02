package com.banking.SecureMobileBankingApplication.Entity;

import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class User {
	 @Id
	 @GeneratedValue(strategy = GenerationType.AUTO)
	 long id;

	 @Column
      String name;
      @Column
     String username;

     @Column
     String password;

     @Column
      String address;
      @Column
     Long number;
     @Column
     String identityProof;
     
    @ManyToOne
     Role roles;
    
    @JsonManagedReference
    @OneToMany(cascade=CascadeType.ALL,mappedBy = "user")
     List <Account>accountList; 
    
    @JsonManagedReference
    @OneToMany(cascade=CascadeType.ALL,mappedBy = "user")
    List<Investment> investmentList;
     
}
