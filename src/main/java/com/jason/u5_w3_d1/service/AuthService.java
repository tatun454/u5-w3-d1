package com.jason.u5_w3_d1.service;

import com.jason.u5_w3_d1.entities.Employee;
import com.jason.u5_w3_d1.repositories.EmployeeRepository;
import com.jason.u5_w3_d1.security.JwtUtils;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final EmployeeRepository employeeRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtils jwtUtils;

    public AuthService(EmployeeRepository employeeRepository, PasswordEncoder passwordEncoder, JwtUtils jwtUtils) {
        this.employeeRepository = employeeRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtUtils = jwtUtils;
    }

    public String authenticate(String email, String password) {
        Employee emp = employeeRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Credenziali non valide"));

        if (emp.getPassword() == null || !passwordEncoder.matches(password, emp.getPassword())) {
            throw new RuntimeException("Credenziali non valide");
        }

        return jwtUtils.generateToken(emp.getEmail());
    }
}
