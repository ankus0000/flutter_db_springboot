package com.example.demo.service;

import com.example.demo.model.Employee;
import com.example.demo.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeService {

    @Autowired
    private EmployeeRepository repo;

    public Employee save(Employee emp){
        if(repo.existsByEmail(emp.getEmail())){
            throw new RuntimeException("Email already exists");

        }
        return repo.save(emp);

    }

    public List<Employee> getAll(){
        return repo.findAll();
    }

}
