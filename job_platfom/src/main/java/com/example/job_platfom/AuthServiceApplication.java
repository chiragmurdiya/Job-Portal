package com.example.job_platfom;

import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;

@SpringBootApplication
@EnableEurekaServer
public class AuthServiceApplication {
    public static void main(String[] args) {
        org.springframework.boot.SpringApplication.run(AuthServiceApplication.class, args);
    }
}
