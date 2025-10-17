package com.NoobCoder.ems.controller;

import com.NoobCoder.ems.service.EmployeeService;
import com.NoobCoder.ems.model.Employee;
import org.springframework.data.domain.Page;


import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/employees")
public class Controller {
    private EmployeeService service;

    public Controller(EmployeeService service){
        this.service = service;
    }
//    @GetMapping
//    public List<Employee> getAllEmployess(){
//        return service.getAllEmployees();
//    }

    @GetMapping("/{id}")
    public ResponseEntity<Employee> getEmployeeByID(@PathVariable Long id){
        return ResponseEntity.ok(service.getEmployeeById(id));
    }

    @PostMapping
    public ResponseEntity<Employee> addEmployee(@RequestBody Employee emp){
        return ResponseEntity.status(HttpStatus.CREATED).body(service.addEmployee(emp));
    }
    @PostMapping("/{id}")
    public ResponseEntity<Employee> updateEmployee(@PathVariable Long id, @RequestBody Employee emp){
        return ResponseEntity.ok(service.updateEmp(id,emp));
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEmployee(@PathVariable Long id) {
        service.deleteEmployee(id);
        return  ResponseEntity.ok().build();

    }

    @GetMapping
    public Page<Employee> getAllEmployees(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "asc") String sortDir) {

        return service.getAllEmployees(page, size, sortBy, sortDir);
    }




}
