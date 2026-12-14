package com.example.demo;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest
@Transactional
class EmpServiceTest {

    @Autowired
    private EmpService service;

    @Test
    void saveEmployeeUpdatesExistingEmployeeWithSameId() {
        Employee first = new Employee();
        first.setEmpId(2);
        first.setEmpName("Rajesh");
        service.saveEmployee(first);

        Employee updated = new Employee();
        updated.setEmpId(2);
        updated.setEmpName("Navin");
        var employees = service.saveEmployee(updated);

        assertEquals(1, employees.size());
        assertEquals("Navin", employees.stream()
                .filter(employee -> employee.getEmpId() == 2)
                .findFirst()
                .orElseThrow()
                .getEmpName());
    }

    @Test
    void getEmployeesReturnsRequestedPage() {
        long employeesBefore = service.getAllEmployees().size();
        for (int id = 91001; id <= 91003; id++) {
            Employee employee = new Employee();
            employee.setEmpId(id);
            employee.setEmpName("Employee " + id);
            service.saveEmployee(employee);
        }

        Page<Employee> employees = service.getEmployees(
                PageRequest.of(0, 2, Sort.by(Sort.Direction.ASC, "empId")));

        assertEquals(employeesBefore + 3, employees.getTotalElements());
        assertEquals(2, employees.getContent().size());
        assertEquals(2, employees.getTotalPages());
        assertEquals(0, employees.getNumber());
    }
}
