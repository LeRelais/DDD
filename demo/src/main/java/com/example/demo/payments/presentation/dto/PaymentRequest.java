package com.example.demo.payments.presentation.dto;

import com.example.demo.payments.application.dto.PaymentCommand;

public record PaymentRequest (
        String paymentKey,
        String orderId,
        Long amount
) {

    public PaymentCommand toCommand() {
        return new PaymentCommand(paymentKey, orderId, amount);
    }
}
