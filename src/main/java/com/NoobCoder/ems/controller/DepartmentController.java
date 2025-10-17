package com.NoobCoder.ems.controller;

import com.NoobCoder.ems.model.Department;
import com.NoobCoder.ems.service.DepartmentService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/departments")
public class DepartmentController {

    private final DepartmentService service;

    public DepartmentController(DepartmentService service) {
        this.service = service;
    }

    // ✅ Create a new department
    @PostMapping
    public Department createDepartment(@RequestBody Department department) {
        return service.saveDepartment(department);
    }

    // ✅ Get all departments
    @GetMapping
    public List<Department> getAllDepartments() {
        return service.getAllDepartments();
    }

    // ✅ Get a single department by ID
    @GetMapping("/{id}")
    public Department getDepartmentById(@PathVariable Long id) {
        return service.getDepartmentById(id)
                .orElseThrow(() -> new RuntimeException("Department not found with ID: " + id));
    }

    // ✅ Delete a department
    @DeleteMapping("/{id}")
    public void deleteDepartment(@PathVariable Long id) {
        service.deleteDepartment(id);
    }
}
