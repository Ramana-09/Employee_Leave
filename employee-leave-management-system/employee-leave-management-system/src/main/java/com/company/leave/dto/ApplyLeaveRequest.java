package com.company.leave.dto;

import com.company.leave.enums.LeaveType;
import lombok.Data;

import java.time.LocalDate;

@Data
public class ApplyLeaveRequest {

    private Long employeeId;

    private LeaveType leaveType;

    private LocalDate startDate;

    private LocalDate endDate;

    private String reason;

}