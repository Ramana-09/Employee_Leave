package com.company.leave.controller;

import com.company.leave.dto.ApplyLeaveRequest;
import com.company.leave.entity.Leave;
import com.company.leave.service.LeaveService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/leaves")
public class LeaveController {

    private final LeaveService leaveService;

    public LeaveController(LeaveService leaveService) {
        this.leaveService = leaveService;
    }

    @PostMapping("/apply")
    public Leave applyLeave(@RequestBody ApplyLeaveRequest request) {
        return leaveService.applyLeave(request);
    }

    @GetMapping
    public List<Leave> getAllLeaves() {
        return leaveService.getAllLeaves();
    }

    @PutMapping("/approve/{id}")
    public Leave approveLeave(@PathVariable Long id) {
        return leaveService.approveLeave(id);
    }

    @PutMapping("/reject/{id}")
    public Leave rejectLeave(@PathVariable Long id) {
        return leaveService.rejectLeave(id);
    }
}
