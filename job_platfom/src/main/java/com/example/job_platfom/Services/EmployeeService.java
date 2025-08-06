package com.example.job_platfom.Services;

import com.example.job_platfom.DTO.EmployeeDto;
import com.example.job_platfom.Entity.Employee;
import com.example.job_platfom.Repositories.EmployeeRepo;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.NoArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class EmployeeService {

    @Autowired
    private EmployeeRepo employeeRepo;

    public EmployeeDto getEmployeeByEmail(String email) {
        Employee emp= employeeRepo.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Employee not found with email: " + email));
        return EmployeeDto.builder()
                .id(emp.getId())
                .name(emp.getName())
                .email(emp.getEmail())
                .phone(emp.getPhone())
                .qualification(emp.getQualification())
                .resumeUrl(emp.getResumeUrl()) // Assuming resumeUrl is a field in Employee
                .build();
    }
    public EmployeeDto updateProfile(EmployeeDto employeeDto) {
        // Fetch existing or create new Employee
        Employee employee = employeeRepo.findByEmail(employeeDto.getEmail())
                .orElseGet(() -> Employee.builder().id(employeeDto.getId()).build());

        // Set values directly
        employee.setName(employeeDto.getName());
        employee.setEmail(employeeDto.getEmail());
        employee.setPhone(employeeDto.getPhone());
        employee.setQualification(employeeDto.getQualification());
        employee.setResumeUrl(employeeDto.getResumeUrl());

        // Save entity
        Employee savedEmployee = employeeRepo.save(employee);

        // Convert to DTO and return
        return EmployeeDto.builder()
                .id(savedEmployee.getId())
                .name(savedEmployee.getName())
                .email(savedEmployee.getEmail())
                .phone(savedEmployee.getPhone())
                .qualification(savedEmployee.getQualification())
                .resumeUrl(savedEmployee.getResumeUrl())
                .build();
    }

}
