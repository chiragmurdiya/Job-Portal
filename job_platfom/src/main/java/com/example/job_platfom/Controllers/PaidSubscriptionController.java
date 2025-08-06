package com.example.job_platfom.Controllers;

import com.example.job_platfom.DTO.PaidSubscriptionDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.InputStreamResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.ByteArrayInputStream;
import java.util.List;

@RestController
@RequestMapping("/api/subscription")
public class PaidSubscriptionController {
    @Autowired
    private com.example.job_platfom.Services.PaidSubscriptionService paidSubscriptionService;

    @PostMapping("/create")
    public ResponseEntity<PaidSubscriptionDto> createSubscription(@RequestBody PaidSubscriptionDto paidSubscriptionDto) {
        try {
            PaidSubscriptionDto createdSubscription = paidSubscriptionService.createSubscription(paidSubscriptionDto);
            return ResponseEntity.ok(createdSubscription);
        } catch (Exception e) {
            return ResponseEntity.status(500).body(null);
        }
    }
    @GetMapping("/user/{userEmail}")
    public ResponseEntity<List<PaidSubscriptionDto>> getSubscriptionByUserEmail(@PathVariable String userEmail) {
        try {
            List<PaidSubscriptionDto> subscription = paidSubscriptionService.getSubscriptionByUserEmail(userEmail);
            if (subscription != null) {
                return ResponseEntity.ok(subscription);
            } else {
                return ResponseEntity.notFound().build();
            }
        } catch (Exception e) {
            return ResponseEntity.status(500).body(null);
        }
    }
    @GetMapping("/all")
    public ResponseEntity<List<PaidSubscriptionDto>> getAllSubscriptions() {
        try {
            List<PaidSubscriptionDto> subscriptions = paidSubscriptionService.getAllSubscriptions();
            return ResponseEntity.ok(subscriptions);
        } catch (Exception e) {
            return ResponseEntity.status(500).body(null);
        }
    }
    @GetMapping("/{employerId}")
    public ResponseEntity<List<PaidSubscriptionDto>> getSubscriptionsByEmployerId(@PathVariable Long employerId) {
        try {
            List<PaidSubscriptionDto> subscriptions = paidSubscriptionService.getSubscriptionsByEmployerId(employerId);
            return ResponseEntity.ok(subscriptions);
        } catch (Exception e) {
            return ResponseEntity.status(500).body(null);
        }
    }
    @GetMapping("/{recruiterId}")
    public ResponseEntity<List<PaidSubscriptionDto>> getSubscriptionsByRecruiterId(@PathVariable Long recruiterId) {
        try {
            List<PaidSubscriptionDto> subscriptions = paidSubscriptionService.getSubscriptionsByRecruiterId(recruiterId);
            return ResponseEntity.ok(subscriptions);
        } catch (Exception e) {
            return ResponseEntity.status(500).body(null);
        }
    }
    @GetMapping("/invoice/{subscriptionId}")
    public ResponseEntity<InputStreamResource> downloadInvoice(@PathVariable Long subscriptionId) {
        try {
            ByteArrayInputStream invoice = paidSubscriptionService.generateInvoice(subscriptionId);

            HttpHeaders headers = new HttpHeaders();
            headers.add("Content-Disposition", "inline; filename=invoice.pdf");

            return ResponseEntity.ok()
                    .headers(headers)
                    .contentType(MediaType.APPLICATION_PDF)
                    .body(new InputStreamResource(invoice));

        } catch (Exception e) {
            return ResponseEntity.internalServerError().build();
        }
    }
}
