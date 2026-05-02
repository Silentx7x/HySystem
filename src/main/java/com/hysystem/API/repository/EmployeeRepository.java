package com.hysystem.API.repository;

import com.hysystem.API.model.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee,Long> {

    boolean existsByEmail(String email);

    List<Employee> findByDepartment(String department);

    List<Employee> findByActive (Boolean active);

    List<Employee> findByDepartmentAndActive (String department, Boolean active);
}
