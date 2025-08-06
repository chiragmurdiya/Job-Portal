package com.example.job_platfom.Services;

import com.example.job_platfom.DTO.RecruiterDTO;
import com.example.job_platfom.Entity.Recruiter;
import com.example.job_platfom.Repositories.RecruiterRepo;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
@NoArgsConstructor
public class RecruiterService {
    @Autowired
    private RecruiterRepo recruiterRepo;

    public RecruiterDTO createOrUpdateRecruiter(RecruiterDTO recruiterDTO) {
        // Find existing or create new Recruiter entity
        Recruiter recruiter = recruiterRepo.findByEmail(recruiterDTO.getRecruiterEmail())
                .orElseGet(() -> Recruiter.builder().id(recruiterDTO.getId()).build());

        // Set or update fields directly
        recruiter.setRecruiterName(recruiterDTO.getRecruiterName());
        recruiter.setRecruiterEmail(recruiterDTO.getRecruiterEmail());
        recruiter.setCompanyName(recruiterDTO.getCompanyName());
        recruiter.setRecruiterPhone(recruiterDTO.getRecruiterPhone());

        // Save entity
        Recruiter savedRecruiter = recruiterRepo.save(recruiter);

        // Return DTO
        return RecruiterDTO.builder()
                .id(savedRecruiter.getId())
                .recruiterName(savedRecruiter.getRecruiterName())
                .recruiterEmail(savedRecruiter.getRecruiterEmail())
                .companyName(savedRecruiter.getCompanyName())
                .recruiterPhone(savedRecruiter.getRecruiterPhone())
                .build();
    }
    public RecruiterDTO getRecruiterByEmail(String email) {
        Recruiter recruiter = recruiterRepo.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Recruiter not found with email: " + email));
        return RecruiterDTO.builder()
                .id(recruiter.getId())
                .recruiterName(recruiter.getRecruiterName())
                .recruiterEmail(recruiter.getRecruiterEmail())
                .companyName(recruiter.getCompanyName())
                .recruiterPhone(recruiter.getRecruiterPhone())
                .build();
    }



}
