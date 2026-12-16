package com.example.demo;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.Mockito.when;
import static org.mockito.Mockito.verify;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(controllers = {DepartmentController.class, EmployeeController.class})
class ServiceControllerAdviceTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private DepartmentService departmentService;

    @MockitoBean
    private JDBFactoryService jdbcFactoryService;

    @MockitoBean
    private EmpService empService;

    @Test
    void malformedDepartmentRequestReturnsBadRequest() throws Exception {
        mockMvc.perform(post("/departments/add")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.status").value(400))
                .andExpect(jsonPath("$.error").value("Bad Request"))
                .andExpect(jsonPath("$.path").value("/departments/add"));
    }

    @Test
    void missingEmployeeReturnsNotFound() throws Exception {
        when(empService.deleteEmpDetails(42))
                .thenThrow(new EmptyResultDataAccessException(1));

        mockMvc.perform(delete("/deleteEmpDetails/42"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.status").value(404))
                .andExpect(jsonPath("$.error").value("Not Found"))
                .andExpect(jsonPath("$.path").value("/deleteEmpDetails/42"));
    }

    @Test
    void departmentConflictReturnsConflict() throws Exception {
        when(departmentService.saveDepartment(org.mockito.ArgumentMatchers.any(Department.class)))
                .thenThrow(new DataIntegrityViolationException("duplicate department"));

        mockMvc.perform(post("/departments/add")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"departmentID":1,"departmentName":"Engineering"}
                                """))
                .andExpect(status().isConflict())
                .andExpect(jsonPath("$.status").value(409))
                .andExpect(jsonPath("$.error").value("Conflict"))
                .andExpect(jsonPath("$.path").value("/departments/add"));
    }

    @Test
    void invalidEmployeeIdReturnsBadRequest() throws Exception {
        mockMvc.perform(delete("/deleteEmpDetails/not-a-number"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.status").value(400))
                .andExpect(jsonPath("$.path").value("/deleteEmpDetails/not-a-number"));
    }

    @Test
    void deletesEmployeeByRequestParameter() throws Exception {
        when(empService.deleteEmpDetails(42)).thenReturn(java.util.List.of());

        mockMvc.perform(delete("/deleteEmpDetails").param("empId", "42"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$").isArray());

        verify(empService).deleteEmpDetails(42);
    }
}
