package com.banking.SecureMobileBankingApplication.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.banking.SecureMobileBankingApplication.Entity.Role;

public interface RoleRepository extends JpaRepository<Role,Long> {

	@Query("SELECT A FROM Role A WHERE A.roleName=:roleName")
	public Role findRoleByRoleName(String roleName);
}
