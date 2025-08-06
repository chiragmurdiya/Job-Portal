package com.example.job_platfom.Repositories;

import com.example.job_platfom.Entity.JobPost;
import com.example.job_platfom.Enum.JobType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;
import java.util.Optional;

@Repository
public interface JobPostRepo extends JpaRepository<JobPost,Long> {

        Optional<List<JobPost>> findByJobTitle(String title);

       Optional<List<JobPost>> findByCompanyName(String companyName);
        Optional<List<JobPost>> findByJobLocation(String location);
        Optional<List<JobPost>> findByJobType(JobType jobType);
        Optional<List<JobPost>> findByRecruiterEmail(String recruiterEmail);
        Optional<List<JobPost>> findByRecruiterEmail(Long recruiterEmail);
}
