package com.example.demo;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class EmpService {
    private final EmployeeRepository empRepository;

    public EmpService(EmployeeRepository empRepository) {
        this.empRepository = empRepository;
    }

    public List<Employee> getAllEmployees() {
        return new ArrayList<>(empRepository.findAll());
    }

    public List<Employee> saveEmployee(Employee employee) {
        empRepository.save(employee);
        return getAllEmployees();
    }

    public List<Employee> deleteEmpDetails(int empId) {
        empRepository.deleteById(empId);
        return getAllEmployees();
    }
}
