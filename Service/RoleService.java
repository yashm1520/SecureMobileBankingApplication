package com.banking.SecureMobileBankingApplication.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.banking.SecureMobileBankingApplication.Entity.Role;
import com.banking.SecureMobileBankingApplication.Repository.RoleRepository;

@Service
public class RoleService {

	@Autowired 
	RoleRepository roleRepository;
	
	public void addRole(Role role) {
		roleRepository.save(role);
	}
	
	public void findRoleByName(String roleName) {
		roleRepository.findRoleByRoleName(roleName);
	}
	
	
}
