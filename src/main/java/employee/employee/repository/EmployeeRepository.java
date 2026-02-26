package employee.employee.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import employee.employee.model.Employee;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {

    boolean existsByEmail(String email);
}
