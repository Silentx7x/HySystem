package com.hysystem.API.service.impl;

import com.hysystem.API.dto.exception.EmailAlreadyExistsException;
import com.hysystem.API.dto.exception.EmployeeNotFoundException;
import com.hysystem.API.dto.request.CreateEmployeeRequest;
import com.hysystem.API.dto.request.UpdateEmployeeRequest;
import com.hysystem.API.dto.response.EmployeeResponse;
import com.hysystem.API.model.Employee;
import com.hysystem.API.repository.EmployeeRepository;
import com.hysystem.API.service.EmployeeService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EmployeeServiceImpl implements EmployeeService {
    private final EmployeeRepository employeeRepository;

    @Override
    public List<EmployeeResponse> findAll(String department, Boolean active) {
        List<Employee> employees;
        if (department != null && active != null){
            employees = employeeRepository.findByDepartmentAndActive(department,active);
        }else if (active != null){
            employees = employeeRepository.findByActive(active);
        } else if (department != null) {
            employees = employeeRepository.findByDepartment(department);
        }else{
            employees = employeeRepository.findAll();
        }
        return employees.stream()
                .map(this::toDTO)
                .toList();
    }

    @Override
    public EmployeeResponse findById(Long id) {
        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() -> new EmployeeNotFoundException(id));
        return toDTO(employee);
    }

    @Override
    public EmployeeResponse create(CreateEmployeeRequest employee) {
        if (employeeRepository.existsByEmail(employee.getEmail())){
            throw new EmailAlreadyExistsException(employee.getEmail());
        }

        Employee employeeCreate = Employee.builder()
                .firstName(employee.getFirstName())
                .lastName(employee.getLastName())
                .email(employee.getEmail())
                .department(employee.getDepartment())
                .salary(employee.getSalary())
                .hireDate(employee.getHireDate())
                .active(true)
                .build();
        employeeRepository.save(employeeCreate);
        return toDTO(employeeCreate);
    }

    @Override
    public EmployeeResponse update(Long id, UpdateEmployeeRequest employee) {
        Employee employeeUpdate = employeeRepository.findById(id)
                .orElseThrow(() -> new EmployeeNotFoundException(id));
        employeeUpdate.setFirstName(employee.getFirstName());
        employeeUpdate.setLastName(employee.getLastName());
        employeeUpdate.setSalary(employee.getSalary());
        employeeUpdate.setDepartment(employee.getDepartment());
        employeeRepository.save(employeeUpdate);
        return toDTO(employeeUpdate);
    }

    @Override
    public void delete(Long id) {
        Employee employee = employeeRepository.findById(id)
                .orElseThrow(()->new EmployeeNotFoundException(id));
        employee.setActive(false);
        employeeRepository.save(employee);
    }

    private EmployeeResponse toDTO(Employee employee){
        return EmployeeResponse.builder()
                .id(employee.getId())
                .firstName(employee.getFirstName())
                .lastName(employee.getLastName())
                .fullName(employee.getFirstName() + " " + employee.getLastName())
                .email(employee.getEmail())
                .salary(employee.getSalary())
                .department(employee.getDepartment())
                .hireDate(employee.getHireDate())
                .active(employee.getActive())
                .createAt(employee.getCreateAT())
                .build();
    }
}
