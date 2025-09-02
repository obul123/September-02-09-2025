package com.projectOne.projectOne.entities;

import java.io.Serializable;
import java.math.BigDecimal;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Employee9001 implements Serializable{
	
	@Id
	private int empId;
	private String empName;
	private String empAddress;
	private BigDecimal empMobileNumber;
	private int empAge;
	public Employee9001() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Employee9001(int empId, String empName, String empAddress, BigDecimal empMobileNumber, int empAge) {
		super();
		this.empId = empId;
		this.empName = empName;
		this.empAddress = empAddress;
		this.empMobileNumber = empMobileNumber;
		this.empAge = empAge;
	}
	public int getEmpId() {
		return empId;
	}
	public void setEmpId(int empId) {
		this.empId = empId;
	}
	public String getEmpName() {
		return empName;
	}
	public void setEmpName(String empName) {
		this.empName = empName;
	}
	public String getEmpAddress() {
		return empAddress;
	}
	public void setEmpAddress(String empAddress) {
		this.empAddress = empAddress;
	}
	public BigDecimal getEmpMobileNumber() {
		return empMobileNumber;
	}
	public void setEmpMobileNumber(BigDecimal empMobileNumber) {
		this.empMobileNumber = empMobileNumber;
	}
	public int getEmpAge() {
		return empAge;
	}
	public void setEmpAge(int empAge) {
		this.empAge = empAge;
	}
	@Override
	public String toString() {
		return "Employee9001 [empId=" + empId + ", empName=" + empName + ", empAddress=" + empAddress
				+ ", empMobileNumber=" + empMobileNumber + ", empAge=" + empAge + "]";
	}
	
}
