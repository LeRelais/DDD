package com.example.demo.payments.application.dto;

import com.example.demo.payments.domain.PaymentFailure;

import java.time.LocalDateTime;
import java.util.UUID;

public record PaymentFailureInfo(
        UUID id,
        String orderId,
        String paymentKey,
        String errorCode,
        String errorMessage,
        Long amount,
        LocalDateTime createdAt
) {
    public static PaymentFailureInfo from(PaymentFailure paymentFailure){
        return new PaymentFailureInfo(
                paymentFailure.getId(),
                paymentFailure.getOrderId(),
                paymentFailure.getPaymentKey(),
                paymentFailure.getErrorCode(),
                paymentFailure.getErrorMessage(),
                paymentFailure.getAmount(),
                paymentFailure.getCreatedAt()
        );
    }
}
