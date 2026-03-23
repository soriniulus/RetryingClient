package com.example.retryingclient.request;

public record ProcessRequest(String idempotencyKey, String payload) {
}
