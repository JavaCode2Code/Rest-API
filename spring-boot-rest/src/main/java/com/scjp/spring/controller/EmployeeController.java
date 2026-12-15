package com.scjp.spring.controller;

import com.scjp.spring.model.Employee;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class EmployeeController {

    @GetMapping("/employee")
    public Employee getEmployee() {
        Employee emp =new Employee();
        emp.setName("Rakesh");
        emp.setAddress("Bandra Mumbai");
        return emp;
    }
}
