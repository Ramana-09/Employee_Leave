package com.company.leave.service.impl;

import com.company.leave.auth.AuthResponse;
import com.company.leave.auth.LoginRequest;
import com.company.leave.auth.RegisterRequest;
import com.company.leave.entity.Employee;
import com.company.leave.enums.Role;
import com.company.leave.repository.EmployeeRepository;
import com.company.leave.security.JwtService;
import com.company.leave.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
public class AuthServiceImpl implements AuthService {

    @Autowired
    private EmployeeRepository employeeRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtService jwtService;

    @Override
    public AuthResponse register(RegisterRequest request) {

        if (employeeRepository.existsByEmail(request.getEmail())) {
            throw new RuntimeException("Email already exists");
        }

        Employee employee = Employee.builder()
                .firstName(request.getFirstName())
                .lastName(request.getLastName())
                .email(request.getEmail())
                .password(passwordEncoder.encode(request.getPassword()))
                .department(request.getDepartment())
                .designation(request.getDesignation())
                .joiningDate(LocalDate.now())
                .leaveBalance(20)
                .role(Role.EMPLOYEE)
                .build();

        employeeRepository.save(employee);

        String token = jwtService.generateToken(employee);

        return new AuthResponse(token);
    }

    @Override
    public AuthResponse login(LoginRequest request) {

        Employee employee = employeeRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new RuntimeException("Invalid Email"));

        if (!passwordEncoder.matches(request.getPassword(), employee.getPassword())) {
            throw new RuntimeException("Invalid Password");
        }

        String token = jwtService.generateToken(employee);

        return new AuthResponse(token);
    }
}