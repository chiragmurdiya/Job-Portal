package com.example.job_platfom.Repositories;

import com.example.job_platfom.Entity.PaidSubscription;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PaidSubscriptionRepo extends JpaRepository<PaidSubscription, Long> {

   List<PaidSubscription>findByRecruiterId(Long recruiterId);
   List<PaidSubscription>findByEmployerId(Long employerId);
   List<PaidSubscription>findByUserEmail(String userEmail);
}
