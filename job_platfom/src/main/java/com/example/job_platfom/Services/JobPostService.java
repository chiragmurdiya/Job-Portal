package com.example.job_platfom.Services;

import com.example.job_platfom.DTO.JobPostDTO;
import com.example.job_platfom.Entity.JobPost;
import com.example.job_platfom.Enum.JobType;
import com.example.job_platfom.Repositories.JobPostRepo;
import lombok.Builder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Builder
public class JobPostService {

    @Autowired
    private JobPostRepo jobPostRepo;

    public JobPostDTO createJobPost(JobPostDTO jobPostDTO) {
        JobPost jobPost = JobPost.builder()
                .id(jobPostDTO.getId()) // Assuming id can be null for new posts
                .jobTitle(jobPostDTO.getJobTitle())
                .jobDescription(jobPostDTO.getJobDescription())
                .companyName(jobPostDTO.getCompanyName())
                .jobLocation(jobPostDTO.getJobLocation())
                .jobType(jobPostDTO.getJobType())
                .build();
        JobPost savedJobPost = jobPostRepo.save(jobPost);
        return JobPostDTO.builder()
                .id(savedJobPost.getId())
                .jobTitle(savedJobPost.getJobTitle())
                .jobDescription(savedJobPost.getJobDescription())
                .companyName(savedJobPost.getCompanyName())
                .jobLocation(savedJobPost.getJobLocation())
                .jobType(savedJobPost.getJobType())
                .build();
    }
    public List<JobPost> getJobPostsByRecruiterEmail(String recruiterEmail ) {
        return jobPostRepo.findByRecruiterEmail(recruiterEmail)
                .orElseThrow(() -> new RuntimeException("Job post not found with id: " + recruiterEmail));
    }
    public List<JobPost> getAllJobPosts() {
        return jobPostRepo.findAll();
    }
    public List<JobPost> getJobPostsByLocation(String location) {
        return jobPostRepo.findByJobLocation(location)
                .orElseThrow(() -> new RuntimeException("No job posts found for location: " + location));
    }
    public List<JobPost> getJobPostsByType(JobType jobType) {
        return jobPostRepo.findByJobType(jobType)
                .orElseThrow(() -> new RuntimeException("No job posts found for type: " + jobType));
    }
    public List<JobPost> getJobPostsByTitle(String jobTitle) {
        return jobPostRepo.findByJobTitle(jobTitle)
                .orElseThrow(() -> new RuntimeException("No job posts found for title: " + jobTitle));
    }
    public List<JobPost> getJobPostsByCompany(String companyName) {
        return jobPostRepo.findByCompanyName(companyName)
                .orElseThrow(() -> new RuntimeException("No job posts found for company: " + companyName));
    }



}
