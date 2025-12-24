package controller;
import java.util.*;



import org.springframework.web.bind.annotation.*;

import model.Employee;


@RestController
@RequestMapping("employees")
public class Employeecontroller {
	
    // In-memory storage
    private Map<Integer, Employee> employeeMap = new HashMap<>();

    // CREATE - POST
    @PostMapping
    public Employee addEmployee(@RequestBody Employee employee) {
        employee.setSalary(employee.getSalary()); // auto salary band
        employeeMap.put(employee.getId(), employee);
        return employee;
    }

    // READ ALL - GET
    @GetMapping
    public Collection<Employee> getAllEmployees() {
        return employeeMap.values();
    }

    // READ BY ID - GET
    @GetMapping("/{id}")
    public Object getEmployeeById(@PathVariable int id) {
        Employee emp = employeeMap.get(id);
        if (emp == null) {
            return "Employee not found";
        }
        return emp;
    }

    // UPDATE - PUT (Business Rules Applied)
    @PutMapping("/{id}")
    public Object updateEmployee(@PathVariable int id,
                                 @RequestBody Employee updatedEmp) {

        Employee existing = employeeMap.get(id);

        if (existing == null) {
            return "Employee not found";
        }

        // Update name
        if (updatedEmp.getName() != null) {
            existing.setName(updatedEmp.getName());
        }

      
        if (updatedEmp.getDepartment() != null &&
            !updatedEmp.getDepartment().equals(existing.getDepartment())) {
            return "Department cannot be changed";
        }

        // Promotion rule
        if (updatedEmp.getDesignation() != null) {
            if (updatedEmp.getSalary() <= existing.getSalary()) {
                return "Salary must increase to change designation";
            }
            existing.setDesignation(updatedEmp.getDesignation());
        }

        // Salary update
        if (updatedEmp.getSalary() > 0) {
            existing.setSalary(updatedEmp.getSalary());
        }

        return existing;
    }

    // DELETE - DELETE
    @DeleteMapping("/{id}")
    public String deleteEmployee(@PathVariable int id) {
        if (employeeMap.remove(id) != null) {
            return "Employee deleted successfully";
        }
        return "Employee not found";
    }
}