package com.example.job_platfom.Controllers;

import com.example.job_platfom.DTO.EmployeeDto;
import com.example.job_platfom.Services.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/employee")
public class EmployeeContr {
    @Autowired
    private EmployeeService employeeService;

    @GetMapping("/{email}")
    public ResponseEntity<EmployeeDto> getEmployeeByEmail(@PathVariable String email) {
        EmployeeDto employeeDto = employeeService.getEmployeeByEmail(email);
        return ResponseEntity.ok(employeeDto);
    }
    @PostMapping("/update")
    public ResponseEntity<EmployeeDto> updateProfile(@RequestBody EmployeeDto employeeDto) {
        EmployeeDto updatedEmployee = employeeService.updateProfile(employeeDto);
        return ResponseEntity.ok(updatedEmployee);
    }


}
