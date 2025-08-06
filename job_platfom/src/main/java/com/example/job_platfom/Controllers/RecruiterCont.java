package com.example.job_platfom.Controllers;

import com.example.job_platfom.DTO.RecruiterDTO;
import com.example.job_platfom.Services.RecruiterService;
import com.fasterxml.jackson.annotation.JacksonAnnotationsInside;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/recruiter")
public class RecruiterCont {

    @Autowired
    private RecruiterService recruiterService;

    @GetMapping("/{email}")
    public ResponseEntity<RecruiterDTO> getRecruiterByEmail( @PathVariable String email) {
        return ResponseEntity.ok(recruiterService.getRecruiterByEmail(email));
    }

    @PostMapping("/update")
    public ResponseEntity<RecruiterDTO> updateProfile(@RequestBody RecruiterDTO recruiterDTO) {
        return ResponseEntity.ok(recruiterService.createOrUpdateRecruiter(recruiterDTO));
    }
}
