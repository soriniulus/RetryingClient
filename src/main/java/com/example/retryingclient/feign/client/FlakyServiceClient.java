package com.example.retryingclient.feign.client;

import com.example.retryingclient.feign.config.FlakyFeignConfig;
import com.example.retryingclient.feign.fallback.FlakyServiceFallback;
import com.example.retryingclient.request.ProcessRequest;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(name = "flakyService",
        url = "http://localhost:8080",
        configuration = FlakyFeignConfig.class,
        fallback = FlakyServiceFallback.class)
@CircuitBreaker(name = "flakyService")
public interface FlakyServiceClient {

    @PostMapping("/process")
    String process(@RequestBody ProcessRequest processRequest);

}
