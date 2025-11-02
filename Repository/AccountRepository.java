package com.banking.SecureMobileBankingApplication.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

import com.banking.SecureMobileBankingApplication.Dto.NomineeDto;
import com.banking.SecureMobileBankingApplication.Entity.Account;
import com.banking.SecureMobileBankingApplication.Entity.Branch;
import com.banking.SecureMobileBankingApplication.Entity.Nominee;
import com.banking.SecureMobileBankingApplication.Entity.User;

public interface AccountRepository extends JpaRepository<Account, Long> {

	public List<Account> findByAccountNumber(long accountnumber);
	
	@Query("SELECT A FROM Account A WHERE A.status='ACTIVE'")
	public List<Account> findAllActiveAccount();
	
	@Query("SELECT A FROM Account A WHERE A.status='INACTIVE'")
	public List<Account> findAllInActiveAccount();
	
	@Query("SELECT A FROM Account A WHERE A.accountType='SAVING'")
	 List<Account> findAllByAccountType();
	
	@Query("SELECT A FROM Account A WHERE A.branch=:branch")
	public List<Account>findAllByBranch(@Param("branch") Branch branchType);
	
	@Query(nativeQuery = true,name="SELECT a FROM Account a WHERE a.user_id = :userId")
	public List<Account> findAllAccountByuserId(@Param("userId") long userId);
	
	@Query("select A.balance from Account AS A where A.accountNumber=:accountNumber")
	public  long findAccountByBalance(@Param("accountNumber") long accountnumber);
	
	@Query("SELECT a.nominee FROM Account a WHERE a.accountNumber = :accountNumber")
	public Nominee findNomineeByAccountNumber(@Param("accountNumber") long accountNumber);
	
	@Query("SELECT a.nominee FROM Account a WHERE a.id = :accountId")
	public Nominee updateNomineeByAccountId(@RequestBody NomineeDto nomineeDto,@Param("accountId") Long accountId);
	
	@Query("SELECT a.user FROM Account a WHERE a.accountNumber= :accountNumber")
	public User fetchUserbyAccountNumber(@Param("accountNumber") Long accountNumber);
	
    @Query("SELECT A.user FROM Account A WHERE A.id= :id")
    public User fetchUserbyAccountId(@Param("id") Long id);
    
    @Query("SELECT A FROM Account A WHERE A.accountNumber= :accountNumber")
    public Account findAccountByAccountNumber(@Param("accountNumber") Long accountNumber);
    
    @Query("SELECT A FROM Account A WHERE A.id= :id")
    public Account findAccountByAccountId(@Param("id") Long id);
    
    @Query("SELECT A FROM Account A where A.status='ACTIVE'")
    public List<Account> findAllAdminActiveAccount();
    
    @Query("SELECT A FROM Account A where A.status='INACTIVE'")
    public List<Account> findAllAdminInActiveAccount();
    
    @Query("SELECT A FROM Account A where A.accountType=:accountType")
    public List<Account> findAllAccountByAccountType(String accountType);
    
    @Query("SELECT A FROM Account A where A.branch=:branch")
    public List<Account> findAllAccountByBranchType(String branch);
    
   
    
    
	
	
	
}
