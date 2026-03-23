package com.example.retryingclient.feign.client;

import com.example.retryingclient.feign.config.FeignConfig;
import com.example.retryingclient.request.ProcessRequest;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(name = "flakyService", url = "http://localhost:8080", configuration = FeignConfig.class)
public interface FlakyServiceClient {

    @GetMapping("/unstable")
    String callUnstable();

    @PostMapping("/process")
    String process(@RequestBody ProcessRequest processRequest);

}
