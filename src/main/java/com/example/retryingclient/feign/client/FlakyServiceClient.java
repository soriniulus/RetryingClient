package com.example.retryingclient.feign.client;

import com.example.retryingclient.feign.config.FlakyFeignConfig;
import com.example.retryingclient.feign.fallback.FlakyServiceFallback;
import com.example.retryingclient.request.ProcessRequest;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(name = "flakyService",
        url = "${feign.client.flakyService.url}",
        configuration = FlakyFeignConfig.class,
        fallback = FlakyServiceFallback.class)
public interface FlakyServiceClient {

    @PostMapping("/process")
    String process(@RequestBody ProcessRequest processRequest);

}
