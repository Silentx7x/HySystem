package com.hysystem.API.service;

import com.hysystem.API.dto.request.CreateEmployeeRequest;
import com.hysystem.API.dto.request.UpdateEmployeeRequest;
import com.hysystem.API.dto.response.EmployeeResponse;

import java.util.List;

public interface EmployeeService {

    //implementar dtos - listo
    List<EmployeeResponse> findAll(String department , Boolean active );

    EmployeeResponse findById(Long id);

    EmployeeResponse create(CreateEmployeeRequest employee);

    EmployeeResponse update(Long id , UpdateEmployeeRequest employee);

    void delete(Long id);
}
