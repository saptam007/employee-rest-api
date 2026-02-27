package employee.employee.service;




import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.*;

import employee.employee.model.Employee;
import employee.employee.repository.EmployeeRepository;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class EmployeeServiceTest {

    @Mock
    private EmployeeRepository repository;

    @InjectMocks
    private EmployeeService service;

    @BeforeEach
    void setup() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void shouldCreateEmployee_whenEmailIsUnique() {

        Employee employee = new Employee(null, "John", "john@test.com", 20000);

        when(repository.existsByEmail(employee.getEmail())).thenReturn(false);
        when(repository.save(employee)).thenReturn(employee);

        Employee saved = service.create(employee);

        assertNotNull(saved);
        verify(repository, times(1)).save(employee);
    }

    @Test
    void shouldThrowException_whenEmailAlreadyExists() {

        Employee employee = new Employee(null, "John", "john@test.com", 20000);

        when(repository.existsByEmail(employee.getEmail())).thenReturn(true);

        RuntimeException exception = assertThrows(
                RuntimeException.class,
                () -> service.create(employee)
        );

        assertEquals("Email already exists", exception.getMessage());
    }

    @Test
    void shouldReturnAllEmployees() {

        when(repository.findAll())
                .thenReturn(List.of(
                        new Employee(1L, "A", "a@test.com", 20000)
                ));

        List<Employee> employees = service.getAll();

        assertEquals(1, employees.size());
    }
}