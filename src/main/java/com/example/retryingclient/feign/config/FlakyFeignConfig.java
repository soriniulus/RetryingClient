package com.example.retryingclient.feign.config;

import feign.Feign;
import io.github.resilience4j.circuitbreaker.CircuitBreakerRegistry;
import io.github.resilience4j.feign.FeignDecorators;
import io.github.resilience4j.feign.Resilience4jFeign;
import io.github.resilience4j.retry.RetryRegistry;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class FlakyFeignConfig {

    @Bean
    public Feign.Builder feignBuilder(CircuitBreakerRegistry cbRegistry, RetryRegistry retryRegistry) {
        return Resilience4jFeign.builder(
                FeignDecorators.builder()
                        .withCircuitBreaker(cbRegistry.circuitBreaker("flakyService"))
                        .withRetry(retryRegistry.retry("flakyService"))
                        .build());
    }
}
