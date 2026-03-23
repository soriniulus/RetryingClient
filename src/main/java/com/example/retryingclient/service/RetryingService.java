package com.example.retryingclient.service;

import com.example.retryingclient.feign.client.FlakyServiceClient;
import com.example.retryingclient.request.ProcessRequest;
import lombok.RequiredArgsConstructor;
import lombok.extern.java.Log;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
@Log
public class RetryingService {

    private final FlakyServiceClient flakyServiceClient;

    public String callWithRetries() {
        long start = System.currentTimeMillis();

        String key = UUID.randomUUID().toString();
        ProcessRequest req = new ProcessRequest(key, "hello");

        for (int attempt = 1; attempt <= 3; attempt++) {
            try {
                System.out.println("Attempt " + attempt);


                String response = flakyServiceClient.process(req);

                long latency = System.currentTimeMillis() - start;
                System.out.println("Success after " + attempt + " attempts. Latency: " + latency + " ms");

                return response;
            } catch (Exception ex) {
                System.out.println("Attempt " + attempt + " failed: " + ex.getMessage());

                if (attempt == 3) {
                    long latency = System.currentTimeMillis() - start;
                    System.out.println("All attempts failed. Total latency: " + latency + " ms");
                    throw ex;
                }
            }
    }

        throw new IllegalStateException("Unexpected retry loop exit");
    }

}
