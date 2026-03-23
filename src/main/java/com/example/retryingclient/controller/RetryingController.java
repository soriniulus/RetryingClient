package com.example.retryingclient.controller;

import com.example.retryingclient.service.RetryingService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class RetryingController {

    private final RetryingService retryingService;

    @GetMapping("/call-flaky")
    public String callFlaky() {
        return retryingService.callWithRetries();
    }

}
