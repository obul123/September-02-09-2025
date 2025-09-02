package com.projectOne.projectOne.entities;

import java.math.BigDecimal;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

@Entity
@Schema(description = "Department")
public class Department9001 {
	
	@Id
	@Schema(description = "Department Id")
	private int deptId;
	@Schema(description = "Department name")
	@NotBlank
	@Size(min = 5 , max = 20 , message ="Department name size should be in betweeen 5 and 20")
	private String deptName;
	@Schema(description = "Department Floor")
	private int deptFloor;
	@NotNull
	@Schema(description = "Department Head")
	private String deptHead;
	@Schema(description = "Department Mobile Number")
	private BigDecimal deptMobileNumber;
	
	@JsonProperty(value = "employee" , required = true)
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "emp_fkey" , referencedColumnName = "empId")
	private Employee9001 employee9001;

	public Department9001() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Department9001(int deptId,
			@NotBlank @Size(min = 5, max = 20, message = "Department name size should be in betweeen 5 and 20") String deptName,
			int deptFloor, @NotNull String deptHead, BigDecimal deptMobileNumber, Employee9001 employee9001) {
		super();
		this.deptId = deptId;
		this.deptName = deptName;
		this.deptFloor = deptFloor;
		this.deptHead = deptHead;
		this.deptMobileNumber = deptMobileNumber;
		this.employee9001 = employee9001;
	}

	public int getDeptId() {
		return deptId;
	}

	public void setDeptId(int deptId) {
		this.deptId = deptId;
	}

	public String getDeptName() {
		return deptName;
	}

	public void setDeptName(String deptName) {
		this.deptName = deptName;
	}

	public int getDeptFloor() {
		return deptFloor;
	}

	public void setDeptFloor(int deptFloor) {
		this.deptFloor = deptFloor;
	}

	public String getDeptHead() {
		return deptHead;
	}

	public void setDeptHead(String deptHead) {
		this.deptHead = deptHead;
	}

	public BigDecimal getDeptMobileNumber() {
		return deptMobileNumber;
	}

	public void setDeptMobileNumber(BigDecimal deptMobileNumber) {
		this.deptMobileNumber = deptMobileNumber;
	}

	public Employee9001 getEmployee9001() {
		return employee9001;
	}

	public void setEmployee9001(Employee9001 employee9001) {
		this.employee9001 = employee9001;
	}

	@Override
	public String toString() {
		return "Department9001 [deptId=" + deptId + ", deptName=" + deptName + ", deptFloor=" + deptFloor
				+ ", deptHead=" + deptHead + ", deptMobileNumber=" + deptMobileNumber + ", employee9001=" + employee9001
				+ "]";
	}

}
