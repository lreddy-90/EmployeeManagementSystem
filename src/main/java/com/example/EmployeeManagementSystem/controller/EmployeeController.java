package com.example.EmployeeManagementSystem.controller;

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

}
