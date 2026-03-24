package com.example.retryingclient.feign.fallback;

import com.example.retryingclient.feign.client.FlakyServiceClient;
import com.example.retryingclient.request.ProcessRequest;
import org.springframework.stereotype.Component;

@Component
public class FlakyServiceFallback implements FlakyServiceClient {

    @Override
    public String process(ProcessRequest processRequest) {
        return "Fallback response: service unavailable";
    }
}
