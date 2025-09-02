package com.projectOne.projectOne.controllers;

import java.io.IOException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.projectOne.projectOne.entities.Department9001;
import com.projectOne.projectOne.entities.Employee9001;
import com.projectOne.projectOne.entities.PaginationStucture;
import com.projectOne.projectOne.entities.User9001;
import com.projectOne.projectOne.entities.WhetherResponse;
import com.projectOne.projectOne.exceptions.NotFoundException;
import com.projectOne.projectOne.security.UserDetailsServiceClass;
import com.projectOne.projectOne.services.MainService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

@RestController
public class MainController {
	
	private final MainService mainService;
	private final UserDetailsServiceClass userDetailsServiceClass;

	@Autowired
	private ApplicationEventPublisher publisher ;
	@Autowired
	private AuthenticationManager authenticationManager;

	public MainController(MainService mainService, UserDetailsServiceClass userDetailsServiceClass) {
		super();
		this.mainService = mainService;
		this.userDetailsServiceClass = userDetailsServiceClass;
	}
	
	@Tag(name = "Department Management" , description = "Manages the Departments")
	@Operation(summary = "Create Department" , description = "This api is used to create department")
	@RequestMapping(method=RequestMethod.POST , value="/department/createDepartment")
	public ResponseEntity createDepartment(@Valid @RequestBody Department9001 department9001)
	{
		Department9001 response = mainService.createDepartment(department9001);
		return new ResponseEntity(response, HttpStatus.CREATED);
	}
	
	
	@Tag(name = "Department Management" , description = "Manages the Departments")
	@Operation(summary = "Fetch Department" , description = "This api is used to fetch all departments")
	@RequestMapping(method=RequestMethod.GET , value="/department/departmentList")
	public ResponseEntity fetchDepartmentList()
	{
		List<Department9001> response = mainService.fetchDepartmentList();
		return new ResponseEntity(response, HttpStatus.OK);
	}
	
	@Tag(name = "Employee Management" , description = "Manages the Employees")
	@Operation(summary = "Create Employee" , description = "This api is used to create Employee")
	@RequestMapping(method=RequestMethod.POST , value="/employee/createEmployee")
	public ResponseEntity createEmploee(@RequestBody Employee9001 employee9001)
	{
		
		Employee9001 result = mainService.createEmployee(employee9001);
		publisher.publishEvent(result);
		return new ResponseEntity(result,HttpStatus.CREATED);
	}
	
	@Tag(name = "Employee Management" , description = "Manages the Employees")
	@Operation(summary = "Fetch Employees" , description = "This api is used to fetch all Employees")
	@RequestMapping(method=RequestMethod.GET , value="/employee/employeeList")
	public ResponseEntity fetchEmployeeList()
	{
		List<Employee9001> response = mainService.fetchEmployeeList();
		return new ResponseEntity(response, HttpStatus.OK);
	}
	
	@Tag(name = "Employee Management" , description = "Manages the Employees")
	@Operation(summary = "Fetch Employees" , description = "This api is used to fetch Employees")
	@RequestMapping(method=RequestMethod.GET , value="/employee/employees")
	public ResponseEntity fetchEmployees(@RequestParam(required = false) String empName 
			, @RequestParam(required = false) Integer empAge , @RequestParam int pageNum , @RequestParam int pageSize)
	{
		Page page = mainService.fetchEmployees(empName,empAge,pageNum,pageSize);
		PaginationStucture<Employee9001> stucture = new PaginationStucture<>();
		stucture.setPageNum(pageNum);
		stucture.setPageSize(pageSize);
		stucture.setTotalNoOfPages(page.getTotalPages());
		stucture.setTotalNoOfRecords((int)page.getTotalElements());
		stucture.setData(page.getContent());
		stucture.setHasNext('N');
		if(pageNum*pageSize<page.getTotalElements())
		{
			stucture.setHasNext('Y');
		}
		return new ResponseEntity(stucture,HttpStatus.OK);
	}
	
	
	@Tag(name = "Employee Management" , description = "Manages the Employees")
	@Operation(summary = "Fetch Employee" , description = "This api is used to fetch Employee")
	@RequestMapping(method=RequestMethod.GET , value="/employee/employee")
	public ResponseEntity fetchEmployee(@RequestParam int empId)
	{
		Employee9001 response = mainService.fetchEmployee(empId);
		if(response==null)
		{
			throw new NotFoundException("Employee not found with id : "+empId);
		}
		return new ResponseEntity(response,HttpStatus.OK);
	}
	
	@Tag(name = "Whether Management" , description = "Manages the Whether")
	@Operation(summary = "Fetch Whether" , description = "This api is used to fetch Whether")
	@RequestMapping(method=RequestMethod.GET , value="/whether/fetchWhether")
	public ResponseEntity fetchEmployee(@RequestParam double latitude , @RequestParam double longitude ) throws IOException
	{
		WhetherResponse response = mainService.fetchWhether(latitude,longitude); 
		return new ResponseEntity(response,HttpStatus.OK);
	}
	
	@Tag(name = "User Management" , description = "Manages the Users")
	@Operation(summary = "Create User" , description = "This api is used to create User")
	@RequestMapping(method=RequestMethod.POST , value="/userManagement/createUser")
	public ResponseEntity createUser(@RequestBody User9001 user9001)
	{
		
		User9001 result = mainService.createUser(user9001);
		return new ResponseEntity(result,HttpStatus.CREATED);
	}
	
	@Tag(name = "User Management" , description = "Manages the Users")
	@Operation(summary = "Fetch User" , description = "This api is used to Fetch User")
	@RequestMapping(method=RequestMethod.GET , value="/userManagement/fetchUser")
	public ResponseEntity createUser(@RequestParam String username)
	{
		
		User9001 result = mainService.fetchUser(username);
		return new ResponseEntity(result,HttpStatus.OK);
	}
	
	@Tag(name = "User Management" , description = "Manages the Users")
	@Operation(summary = "Generate Token" , description = "This api is create jwt token")
	@RequestMapping(method=RequestMethod.POST , value="/userManagement/generateJwtToken")
	public ResponseEntity createUser(@RequestParam String username , @RequestParam String password)
	{
		Authentication authentication = authenticationManager
				.authenticate(new UsernamePasswordAuthenticationToken(username, password));
		if(!authentication.isAuthenticated())
		{
			throw new NotFoundException("user not found with username "+username);
		}
		UserDetails details = userDetailsServiceClass.loadUserByUsername(username);
		String token = mainService.generateToken(details);
		return new ResponseEntity(token,HttpStatus.OK);
	}

}
