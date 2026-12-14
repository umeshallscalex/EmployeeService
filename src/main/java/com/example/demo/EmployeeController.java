package com.example.demo;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Set;

@RestController

@RequestMapping("")
public class EmployeeController {

    private static final int MAX_PAGE_SIZE = 100;
    private static final Set<String> SORTABLE_FIELDS =
            Set.of("empId", "empName", "departmentID", "salary");

    @Autowired
    EmpService empService;

    @RequestMapping("/HelloWorld")
    public String helloWorld() {
        return "Hello, World!";
    }

    @GetMapping("/getEmpDetails")
    public List<Employee> getEmpDetails() {
        return empService.getAllEmployees();
    }

    @GetMapping("/getEmpDetails/page")
    public Page<Employee> getEmpDetailsPage(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "empId") String sortBy,
            @RequestParam(defaultValue = "ASC") String direction) {
        if (page < 0) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "page must be zero or greater");
        }
        if (size < 1 || size > MAX_PAGE_SIZE) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "size must be between 1 and " + MAX_PAGE_SIZE);
        }
        if (!SORTABLE_FIELDS.contains(sortBy)) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Unsupported sortBy field");
        }

        Sort.Direction sortDirection;
        try {
            sortDirection = Sort.Direction.fromString(direction);
        } catch (IllegalArgumentException exception) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "direction must be ASC or DESC");
        }

        Pageable pageable = PageRequest.of(page, size, Sort.by(sortDirection, sortBy));
        return empService.getEmployees(pageable);
    }

    @PostMapping("/addEmpDetails")
    public List<Employee> addEmpDetails(@RequestBody Employee employee) {
        return empService.saveEmployee(employee);
    }

    @PutMapping("/updateEmpDetails")
    public List<Employee> updateEmpDetails(@RequestBody Employee employee) {
        return empService.saveEmployee(employee);
    }

    @DeleteMapping("/deleteEmpDetails/{empId}")
    public List<Employee> deleteEmpDetails(@PathVariable int empId) {
        return empService.deleteEmpDetails(empId);
    }
    
}
