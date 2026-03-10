package com.example.demo.payments.infrastructure;

import com.example.demo.payments.domain.PaymentFailure;
import com.example.demo.payments.domain.PaymentFailureRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

@Repository
@RequiredArgsConstructor
public class PaymentFailureRepositoryAdapter implements PaymentFailureRepository {
    private final PaymentFailureJpaRepository paymentFailureJpaRepository;

    @Override
    public PaymentFailure save(PaymentFailure failure){
        return paymentFailureJpaRepository.save(failure);
    }
}
