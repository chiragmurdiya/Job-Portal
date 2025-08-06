package com.example.job_platfom.Entity;

import com.example.job_platfom.Enum.PaymentStatus;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class PaidSubscription {
    @Id
    @GeneratedValue(strategy = jakarta.persistence.GenerationType.IDENTITY)
    private Long id;
    private Long recruiterId;
    private Long employerId;
    private Long planId;
    private Double amountPaid;// Amount paid for the subscription
    private String currency; // Currency in which the payment was made
    private String userEmail; // Email of the user who subscribed
    private String startDate; // Use appropriate date type if needed
    private String endDate;// Use appropriate date type if needed
    private PaymentStatus paymentStatus; // Enum for payment status
    private String invoiceUrl; // URL to the invoice document
}
