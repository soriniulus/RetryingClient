package com.example.retryingclient;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
public class RetryingClientApplication {

    public static void main(String[] args) {
        SpringApplication.run(RetryingClientApplication.class, args);
    }

}
