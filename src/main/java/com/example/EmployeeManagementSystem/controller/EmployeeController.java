package com.example.EmployeeManagementSystem.controller;

import com.example.EmployeeManagementSystem.model.Employee;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api")
public class EmployeeController {

    @GetMapping("/employees")
    public String getEmployeeName(@RequestParam String name){
        return name;
    }
    @GetMapping("/employees/{id}")
    public String getEmployeeById(@PathVariable("id") int id){
        return id+"";
    }

    @PostMapping("/employees")
    public Employee getEmployeeInfo(@Valid Employee employee){
        return employee;
    }

    @DeleteMapping("/employees/{id}")
    public int deleteEmployeeById(@PathVariable("id") int id){
        return id;
    }

}
