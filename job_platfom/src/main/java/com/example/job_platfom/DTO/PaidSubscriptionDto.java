package com.example.job_platfom.DTO;

import com.example.job_platfom.Enum.PaymentStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class PaidSubscriptionDto {
    private Long id;
    private Long recruiterId;
    private Long employerId;
    private Long planId;
    private Double amountPaid;
    private String currency; // e.g., USD, EUR
    private String userEmail;
    private String startDate; // Use appropriate date type if needed
    private String endDate;// Use appropriate date type if needed
    private PaymentStatus paymentStatus; // Enum for payment status
    private String invoiceUrl; // URL to the invoice document

}
