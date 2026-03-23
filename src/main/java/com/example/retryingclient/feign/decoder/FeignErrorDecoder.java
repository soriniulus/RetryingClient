package com.example.retryingclient.feign.decoder;

import feign.Response;
import feign.codec.ErrorDecoder;

public class FeignErrorDecoder implements ErrorDecoder {

    @Override
    public Exception decode(String s, Response response) {
        if (response.status() >= 500) {
            return new RuntimeException("Server error: " + response.status());
        }
        return new RuntimeException("Client error: " + response.status());
    }
}
