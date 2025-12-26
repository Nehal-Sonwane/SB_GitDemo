package com.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.CrudRepository;

import com.Entity.Employee;

public interface EmployeeRepo extends CrudRepository<Employee, Integer>{

}
