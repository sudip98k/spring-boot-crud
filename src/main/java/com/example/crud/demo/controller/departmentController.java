package com.example.crud.demo.controller;

import com.example.crud.demo.entities.Department;
import com.example.crud.demo.entities.Employee;
import com.example.crud.demo.service.DepartmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class departmentController {
    @Autowired
    private DepartmentService departmentService;

    @PostMapping
    public Department create(@RequestBody Department department){
        return  departmentService.createDepartment(department);
    }

    @PostMapping("/{id}/employee")
    public Employee addEmployee(@PathVariable Long id,@RequestBody Employee employee){
        return departmentService.addEmployee(id,employee);
    }

    @GetMapping
    public Map<String, List<Employee>> getMappedDepartments(){
        return  departmentService.getAllDepartmenstMapped();
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id){
        departmentService.deleteDept(id);
    }
}
