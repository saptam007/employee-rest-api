package employee.employee.controller;

import org.springframework.web.bind.annotation.*;

import employee.employee.model.Employee;
import employee.employee.service.EmployeeService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import org.springframework.http.ResponseEntity;
import java.util.List;

@RestController
@RequestMapping("/api/employees")
@CrossOrigin(origins = "*")
@RequiredArgsConstructor
public class EmployeeController {

    private final EmployeeService service;

    @PostMapping
    public ResponseEntity<Employee> create(
            @Valid @RequestBody Employee employee) {

        Employee saved = service.create(employee);
        return ResponseEntity.status(201).body(saved);
    }

    @GetMapping
    public List<Employee> getAll() {
        return service.getAll();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        System.out.println("Deleting employee with id: " + id);
        service.delete(id);
        return ResponseEntity.noContent().build(); 
    }
}