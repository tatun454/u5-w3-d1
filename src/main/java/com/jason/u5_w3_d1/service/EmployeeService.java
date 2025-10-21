package com.jason.u5_w3_d1.service;

import com.jason.u5_w3_d1.entities.Employee;
import com.jason.u5_w3_d1.exceptions.NotFoundException;
import com.jason.u5_w3_d1.repositories.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeService {

    @Autowired
    private EmployeeRepository employeeRepository;

    public Employee findById(Long id) {
        return employeeRepository.findById(id).orElseThrow(() -> new NotFoundException("Employee not found"));
    }

    public Employee save(Employee e) {
        return employeeRepository.save(e);
    }

    public List<Employee> findAll() {
        return employeeRepository.findAll();
    }

    public Employee findByIdAndUpdate(Long id, Employee body) {
        Employee existing = findById(id);
        existing.setUsername(body.getUsername());
        existing.setName(body.getName());
        existing.setSurname(body.getSurname());
        existing.setEmail(body.getEmail());
        return employeeRepository.save(existing);
    }

    public void findByIdAndDelete(Long id) {
        Employee existing = findById(id);
        employeeRepository.delete(existing);
    }
}
