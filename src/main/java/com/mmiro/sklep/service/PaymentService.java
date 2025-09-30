package com.mmiro.sklep.service;

public interface PaymentService {
    public String createCheckoutSession(String rentalId);
    public void handleWebhook(String payload, String signature);
}
