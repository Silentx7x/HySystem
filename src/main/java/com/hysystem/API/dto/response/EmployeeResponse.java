package com.hysystem.API.dto.response;


import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Getter
@Builder
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class EmployeeResponse {

    private Long id;
    private String firstName;
    private String lastName;
    private String fullName;
    private String email;
    private BigDecimal salary;
    private String department;
    private LocalDate hireDate;
    private Boolean active;
    private LocalDateTime createAt;

}
