package employee.employee.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import employee.employee.model.Employee;
import employee.employee.repository.EmployeeRepository;

import java.util.List;


@Service
@RequiredArgsConstructor
public class EmployeeService {

    private final EmployeeRepository repository;

    public Employee create(Employee employee) {

        if (repository.existsByEmail(employee.getEmail())) {
            throw new RuntimeException("Email already exists");
        }

        return repository.save(employee);
    }

    public List<Employee> getAll() {
        return repository.findAll();
    }

    public void delete(Long id) {

        if (!repository.existsById(id)) {
            throw new RuntimeException("Employee not found");
        }

        repository.deleteById(id);
    }
}
