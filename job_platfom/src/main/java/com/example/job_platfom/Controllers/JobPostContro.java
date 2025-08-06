package com.example.job_platfom.Controllers;

import com.example.job_platfom.DTO.JobPostDTO;
import com.example.job_platfom.Entity.JobPost;
import com.example.job_platfom.Enum.JobType;
import com.example.job_platfom.Services.JobPostService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/jobpost")
public class JobPostContro {

    @Autowired
    private JobPostService jobPostService;

    @GetMapping
       public ResponseEntity<List<JobPost>> getAllJobPosts(){
            return ResponseEntity.ok(jobPostService.getAllJobPosts());
        }

    @GetMapping("/{recruiterEmail}")
        public ResponseEntity<List<JobPost>> getJobPostByRecruiterEmail(@PathVariable String recruiterEmail) {
            return ResponseEntity.ok(jobPostService.getJobPostsByRecruiterEmail(recruiterEmail));
        }
    @GetMapping("/search/{location}")
        public ResponseEntity<List<JobPost>> getJobPostsByLocation(@PathVariable String location) {
            return ResponseEntity.ok(jobPostService.getJobPostsByLocation(location));
        }
    @GetMapping("/search/{jobType}")
        public ResponseEntity<List<JobPost>> getJobPostsByType(@PathVariable JobType jobType) {
            return ResponseEntity.ok(jobPostService.getJobPostsByType(jobType));
        }
    @GetMapping("/search/{jobTitle}")
        public ResponseEntity<List<JobPost>> getJobPostsByTitle(@PathVariable String jobTitle) {
            return ResponseEntity.ok(jobPostService.getJobPostsByTitle(jobTitle));
        }
    @GetMapping("/search/{companyName}")
        public ResponseEntity<List<JobPost>> getJobPostsByCompany(@PathVariable String companyName) {
            return ResponseEntity.ok(jobPostService.getJobPostsByCompany(companyName));
        }


        @PostMapping("/create")
        public ResponseEntity<JobPostDTO> createJobPost(@RequestBody JobPostDTO jobPostDTO) {
            return ResponseEntity.ok(jobPostService.createJobPost(jobPostDTO));
        }

}
