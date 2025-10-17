package com.NoobCoder.ems.service;

import com.NoobCoder.ems.model.Department;
import com.NoobCoder.ems.model.Employee;
import com.NoobCoder.ems.repository.EmployeeRepository;
import com.NoobCoder.ems.repository.DepartmentRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

@Service
public class EmployeeService {

    private final EmployeeRepository employeeRepo;
    private final DepartmentRepository departmentRepo;

    // ✅ Constructor injection for both repositories
    public EmployeeService(EmployeeRepository employeeRepo, DepartmentRepository departmentRepo) {
        this.employeeRepo = employeeRepo;
        this.departmentRepo = departmentRepo;
    }

    // ✅ Fetch by ID
    public Employee getEmployeeById(Long id) {
        return employeeRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Employee not found with ID: " + id));
    }

    // ✅ Add employee with department link fix
    public Employee addEmployee(Employee emp) {
        if (emp.getDepartment() != null && emp.getDepartment().getId() != null) {
            Department dept = departmentRepo.findById(emp.getDepartment().getId())
                    .orElseThrow(() -> new RuntimeException("Department not found with ID: " + emp.getDepartment().getId()));
            emp.setDepartment(dept);
        }
        return employeeRepo.save(emp);
    }

    // ✅ Update employee
    public Employee updateEmp(Long id, Employee empData) {
        Employee emp = getEmployeeById(id);
        emp.setName(empData.getName());
        emp.setEmail(empData.getEmail());
        emp.setSalary(empData.getSalary());

        if (empData.getDepartment() != null && empData.getDepartment().getId() != null) {
            Department dept = departmentRepo.findById(empData.getDepartment().getId())
                    .orElseThrow(() -> new RuntimeException("Department not found with ID: " + empData.getDepartment().getId()));
            emp.setDepartment(dept);
        }

        return employeeRepo.save(emp);
    }

    // ✅ Delete employee safely
    public void deleteEmployee(Long id) {
        if (!employeeRepo.existsById(id)) {
            throw new RuntimeException("Employee not found");
        }
        employeeRepo.deleteById(id);
    }

    // ✅ Pagination and sorting
    public Page<Employee> getAllEmployees(int page, int size, String sortBy, String sortDir) {
        Sort sort = sortDir.equalsIgnoreCase("asc")
                ? Sort.by(sortBy).ascending()
                : Sort.by(sortBy).descending();

        Pageable pageable = PageRequest.of(page, size, sort);
        return employeeRepo.findAll(pageable);
    }
}
