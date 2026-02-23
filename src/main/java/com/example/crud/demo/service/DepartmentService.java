package com.example.crud.demo.service;

import com.example.crud.demo.entities.Department;
import com.example.crud.demo.entities.Employee;
import com.example.crud.demo.repository.DepartmentRepository;
import com.example.crud.demo.repository.EmployeeRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class DepartmentService {
    @Autowired
    private DepartmentRepository departmentRepository;
    @Autowired
    private EmployeeRepository employeeRepository;

    public Department createDepartment(Department dept){
        return departmentRepository.save(dept);
    }

    @Transactional
    public Employee addEmployee(Long deptId,Employee emp){
        Department dept = departmentRepository.findById(deptId).orElseThrow(()->new RuntimeException("Dept not found"));
        emp.setDepartment(dept);
        return employeeRepository.save(emp);
    }

    public List<Department> getAll(){
        return departmentRepository.findAll();
    }

    public Map<String,List<Employee>> getAllDepartmenstMapped(){
        List<Department> departments = departmentRepository.findAll();
        return departments.stream().collect(Collectors.toMap(Department::getName,Department::getEmployees));
    }

    public void deleteDept(Long id){
        departmentRepository.deleteById(id);
    }
}
