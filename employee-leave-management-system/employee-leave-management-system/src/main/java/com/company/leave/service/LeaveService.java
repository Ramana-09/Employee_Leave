package com.company.leave.service;

import com.company.leave.dto.ApplyLeaveRequest;
import com.company.leave.entity.Leave;

import java.util.List;

public interface LeaveService {

    Leave applyLeave(ApplyLeaveRequest request);

    List<Leave> getAllLeaves();

    Leave approveLeave(Long leaveId);

    Leave rejectLeave(Long leaveId);

}
