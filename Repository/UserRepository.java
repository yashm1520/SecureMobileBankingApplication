package com.banking.SecureMobileBankingApplication.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.banking.SecureMobileBankingApplication.Entity.Role;
import com.banking.SecureMobileBankingApplication.Entity.User;

public interface UserRepository  extends JpaRepository<User, Long>{

	
	public User findByUsername(String username);
	
	@Query(value = "SELECT r.* FROM role r JOIN user u ON u.roles_id = r.id WHERE u.id = :userId", nativeQuery = true)
	public Role findRoleByuserId(@Param("userId") long id);
	
	@Query("DELETE  FROM User U where U.id = :userId")
	public void deleteUserByUserId(@Param("userId") long userId);
	
}
