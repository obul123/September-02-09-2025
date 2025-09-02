package com.projectOne.projectOne.services;

import java.io.IOException;
import java.util.List;
import java.util.Optional;

import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import com.projectOne.projectOne.config.JwtConfig;
import com.projectOne.projectOne.entities.Department9001;
import com.projectOne.projectOne.entities.Employee9001;
import com.projectOne.projectOne.entities.User9001;
import com.projectOne.projectOne.entities.WhetherResponse;
import com.projectOne.projectOne.externalApis.CommonApiUtils;
import com.projectOne.projectOne.repositories.Department9001Repo;
import com.projectOne.projectOne.repositories.Employee9001Repo;
import com.projectOne.projectOne.repositories.User9001Repo;

import jakarta.validation.Valid;

@Service
public class MainService {
	
	private final Employee9001Repo employee9001Repo;
	private final Department9001Repo department9001Repo;
	private final CommonApiUtils commonApiUtils;
	private final User9001Repo user9001Repo;
	private final JwtConfig jwtConfig;
	
	public MainService(Employee9001Repo employee9001Repo, Department9001Repo department9001Repo, CommonApiUtils commonApiUtils, User9001Repo user9001Repo, JwtConfig jwtConfig) {
		this.employee9001Repo = employee9001Repo;
		this.department9001Repo = department9001Repo;
		this.commonApiUtils = commonApiUtils;
		this.user9001Repo = user9001Repo;
		this.jwtConfig = jwtConfig;
	}

	public Department9001 createDepartment(@Valid Department9001 department9001) {
		return department9001Repo.save(department9001);
	}

	public List<Department9001> fetchDepartmentList() {
		return department9001Repo.findAll();
	}

	@CachePut(value = "emp" , key="#employee9001.empId")
	public Employee9001 createEmployee(Employee9001 employee9001) {
		return employee9001Repo.save(employee9001);
	}

	public List<Employee9001> fetchEmployeeList() {
		return employee9001Repo.findAll();
	}

	public Page fetchEmployees(String empName, Integer empAge, int pageNum, int pageSize) {
		
		Pageable pageable = PageRequest.of(pageNum-1, pageSize);
		return employee9001Repo.fetchEmployess(empName,empAge,pageable);
		
		
	}

	@Cacheable(value = "emp" , key="#empId")
	public Employee9001 fetchEmployee(int empId) {
		Optional<Employee9001> ops = employee9001Repo.findById(empId);
		if(ops.isEmpty())
			return null;
		return ops.get();
	}

	public WhetherResponse fetchWhether(double latitude, double longitude) throws IOException {
		return commonApiUtils.fetchWhether(latitude,longitude);
	}

	public User9001 createUser(User9001 user9001) {
		return user9001Repo.save(user9001);
	}

	public User9001 fetchUser(String username) {
		Optional<User9001> user = user9001Repo.findById(username);
		if(user.isEmpty())
			return null;
		return user.get();
	}

	public String generateToken(UserDetails userDetails) {
		return jwtConfig.generateToken(userDetails);
	}
	
	

}
