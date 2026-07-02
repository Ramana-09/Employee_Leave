package com.company.leave.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class EmployeeResponseDTO {

    private Long employeeId;

    private String firstName;

    private String lastName;

    private String email;

    private String department;

    private String designation;

    private Integer leaveBalance;

    private String role;
}
