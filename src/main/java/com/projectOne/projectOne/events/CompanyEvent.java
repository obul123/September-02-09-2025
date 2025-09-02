package com.projectOne.projectOne.events;

import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

import com.projectOne.projectOne.entities.Employee9001;

@Component
public class CompanyEvent {
	
	@EventListener
	public void employeeListener(Employee9001 employee9001)
	{
		System.out.println("Employee registered into the company successfully with empId :- "+employee9001.getEmpId());
	}

}
