package com.example.job_platfom.Services;

import com.example.job_platfom.DTO.EmailRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class MailService {

    @Autowired
    private JavaMailSender javaMailSender;
    // Method to send an email
    public String sendEmail(EmailRequest emailRequest) {
        try {
            SimpleMailMessage mailMessage = new SimpleMailMessage();
            mailMessage.setTo(emailRequest.getTo());
            mailMessage.setSubject(emailRequest.getSubject());
            mailMessage.setText(emailRequest.getBody());
            // Send the email
            javaMailSender.send(mailMessage);
            return "Email sent successfully";
        } catch (Exception e) {

            return "Error sending email";
        }
    }

}
