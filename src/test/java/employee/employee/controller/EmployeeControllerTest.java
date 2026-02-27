package employee.employee.controller;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.http.MediaType;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;

import employee.employee.model.Employee;
import employee.employee.service.EmployeeService;

@WebMvcTest(controllers = EmployeeController.class) 
public class EmployeeControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private EmployeeService service;

     @Test
    void shouldReturnAllEmployees() throws Exception {

        Employee emp = new Employee(1L, "John", "john@test.com", 20000);

        Mockito.when(service.getAll()).thenReturn(List.of(emp));

        mockMvc.perform(get("/api/employees"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.size()").value(1));
    }

    @Test
    void shouldCreateEmployee() throws Exception {

        Employee emp = new Employee(1L, "John", "john@test.com", 20000);

        Mockito.when(service.create(Mockito.any(Employee.class)))
                .thenReturn(emp);

        mockMvc.perform(post("/api/employees")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                  "name": "John",
                                  "email": "john@test.com",
                                  "salary": 20000
                                }
                                """))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.name").value("John"));
    }

    @Test
    void shouldDeleteEmployee() throws Exception {

        Long employeeId = 1L;

        Mockito.doNothing().when(service).delete(employeeId);

        mockMvc.perform(delete("/api/employees/{id}", employeeId))
                .andExpect(status().isNoContent());
    }


}
