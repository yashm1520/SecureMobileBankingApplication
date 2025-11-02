package com.banking.SecureMobileBankingApplication.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.banking.SecureMobileBankingApplication.Entity.Investment;

public interface InvestmentRepository extends JpaRepository<Investment, Long> {

}
