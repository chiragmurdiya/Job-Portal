package com.example.job_platfom.Services;

import com.example.job_platfom.DTO.PaidSubscriptionDto;
import com.example.job_platfom.Entity.PaidSubscription;
import com.example.job_platfom.Repositories.PaidSubscriptionRepo;
import com.example.job_platfom.Security.InvoiceGenerator;
import lombok.Builder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.ByteArrayInputStream;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Builder
public class PaidSubscriptionService {
    @Autowired
    private PaidSubscriptionRepo paidSubscriptionRepo;

    public PaidSubscriptionDto createSubscription(PaidSubscriptionDto subscriptionDto) {
        PaidSubscription subscription = PaidSubscription.builder()
                .id(subscriptionDto.getId())
                .paymentStatus(subscriptionDto.getPaymentStatus())
                .startDate(subscriptionDto.getStartDate())
                .endDate(subscriptionDto.getEndDate())
                .employerId(subscriptionDto.getEmployerId())
                .recruiterId(subscriptionDto.getRecruiterId())
                .planId(subscriptionDto.getPlanId())
                .userEmail(subscriptionDto.getUserEmail())
                .invoiceUrl(subscriptionDto.getInvoiceUrl())
                .build();
        PaidSubscription savedSubscription = paidSubscriptionRepo.save(subscription);
        return mapToDto(savedSubscription);

    }

    private PaidSubscriptionDto mapToDto(PaidSubscription subscription) {
        return PaidSubscriptionDto.builder()
                .id(subscription.getId())
                .paymentStatus(subscription.getPaymentStatus())
                .startDate(subscription.getStartDate())
                .endDate(subscription.getEndDate())
                .employerId(subscription.getEmployerId())
                .recruiterId(subscription.getRecruiterId())
                .planId(subscription.getPlanId())
                .userEmail(subscription.getUserEmail())
                .invoiceUrl(subscription.getInvoiceUrl())
                .build();
    }
    public List<PaidSubscriptionDto> getSubscriptionsByEmployerId(Long employerId) {
        List<PaidSubscription> subscriptions = paidSubscriptionRepo.findByEmployerId(employerId);
        return subscriptions.stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());
    }
    public List<PaidSubscriptionDto> getSubscriptionsByRecruiterId(Long recruiterId) {
        List<PaidSubscription> subscriptions = paidSubscriptionRepo.findByRecruiterId(recruiterId);
        return subscriptions.stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());
    }
    public List<PaidSubscriptionDto> getSubscriptionByUserEmail(String userEmail) {
        List<PaidSubscription> subscriptions = paidSubscriptionRepo.findByUserEmail(userEmail);
        return subscriptions.stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());
    }
    public List<PaidSubscriptionDto> getAllSubscriptions() {
        List<PaidSubscription> subscriptions = paidSubscriptionRepo.findAll();
        return subscriptions.stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());
    }
    public ByteArrayInputStream generateInvoice(Long id) {
        PaidSubscription subscription = paidSubscriptionRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Subscription not found with id: " + id));

         return InvoiceGenerator.generateInvoice(subscription);
    }
}
