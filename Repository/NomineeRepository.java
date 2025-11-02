package com.banking.SecureMobileBankingApplication.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.banking.SecureMobileBankingApplication.Entity.Nominee;

public interface NomineeRepository extends JpaRepository<Nominee, Long> {

}
