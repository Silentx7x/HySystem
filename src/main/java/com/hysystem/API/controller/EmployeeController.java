package com.hysystem.API.controller;

import com.hysystem.API.dto.request.CreateEmployeeRequest;
import com.hysystem.API.dto.request.UpdateEmployeeRequest;
import com.hysystem.API.dto.response.EmployeeResponse;
import com.hysystem.API.service.EmployeeService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/employees")
public class EmployeeController {
    private final EmployeeService employeeService;
    @GetMapping
    public ResponseEntity<List<EmployeeResponse>> getAllEmployees(
            @RequestParam(required = false) String department,
            @RequestParam(required = false)  Boolean active){
        return ResponseEntity.ok(employeeService.findAll(department,active));
    }

    @GetMapping("/{id}")
    public ResponseEntity<EmployeeResponse> getByIdEmployee( @PathVariable Long id){
        return ResponseEntity.ok(employeeService.findById(id));
    }

    @PostMapping
    public ResponseEntity<EmployeeResponse> postEmployee(@Valid @RequestBody CreateEmployeeRequest employeeCreate){
        return ResponseEntity.ok(employeeService.create(employeeCreate));
    }

    @PutMapping("/{id}")
    public ResponseEntity<EmployeeResponse> putEmployee(@PathVariable Long id,
                                                        @Valid @RequestBody UpdateEmployeeRequest employeeUpdate){
        return ResponseEntity.ok(employeeService.update(id,employeeUpdate));
    }

    @DeleteMapping("/{id}")
    public void deleteEmployee(@PathVariable Long id){
        employeeService.delete(id);
    }

}
