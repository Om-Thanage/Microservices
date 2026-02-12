package com.example.lab1;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class EmployeeController {

    @Autowired
    private Employee employee;

    @GetMapping("/employee")
    public String getEmployee(@org.springframework.web.bind.annotation.RequestParam int id, 
                              @org.springframework.web.bind.annotation.RequestParam String name) {
        employee.setId(id);
        employee.setName(name);
        return employee.toString();
    }
}
