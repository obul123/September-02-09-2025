package com.projectOne.projectOne.repositories;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.projectOne.projectOne.entities.Employee9001;

@Repository
public interface Employee9001Repo extends JpaRepository<Employee9001, Integer> {

	@Query(value = "select *from employee9001 where (emp_name=?1 or ?1 is null) and (emp_age=?2 or ?2 is null)", 
			countQuery = "select count(*) from employee9001 where (emp_name=?1 or ?1 is null) and (emp_age=?2 or ?2 is null)", 
			nativeQuery = true)
	Page fetchEmployess(String empName, Integer empAge, Pageable pageable);

}
