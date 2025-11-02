package com.banking.SecureMobileBankingApplication.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.banking.SecureMobileBankingApplication.Entity.Role;
import com.banking.SecureMobileBankingApplication.Service.RoleService;

@RestController
@RequestMapping("")
@EnableWebSecurity
public class RoleController {

	
	@Autowired
	
	RoleService roleService;
	
	@PostMapping("/admin/add")
	public void addRole(@RequestBody Role role) {
		roleService.addRole(role);
	}
}
