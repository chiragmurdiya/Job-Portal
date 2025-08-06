package com.example.job_platfom.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.JavaMailSenderImpl;

@Configuration
public class MailConfig {
    @Bean
    public JavaMailSender getJavaMailSender() {
        JavaMailSenderImpl javaMailSender = new JavaMailSenderImpl();
        javaMailSender.setHost("smtp.example.com"); // Replace with your SMTP host
        javaMailSender.setPort(587); // Replace with your SMTP port
        javaMailSender.setUsername("chiragmurdiya04@gmail.com");
        javaMailSender.setPassword("your_password"); // Replace with your SMTP password
        javaMailSender.getJavaMailProperties().put("mail.transport.protocol", "smtp");
        javaMailSender.getJavaMailProperties().put("mail.smtp.auth", "true");
        javaMailSender.getJavaMailProperties().put("mail.smtp.starttls.enable", "true");
        javaMailSender.getJavaMailProperties().put("mail.debug", "true");
        return javaMailSender;
    }

}
