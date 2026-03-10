package com.example.demo.payments.application.client;

import com.example.demo.payments.application.client.dto.TossPaymentResponse;
import com.example.demo.payments.application.dto.PaymentCommand;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.client.HttpStatusCodeException;
import org.springframework.web.client.RestClient;

import java.net.URI;
import java.nio.charset.StandardCharsets;
import java.util.Base64;
import java.util.HashMap;
import java.util.Map;


@RequiredArgsConstructor
@Component
public class TossPaymentClient {
    private static final String CONFIRM_URL = "https://api.tosspayments.com/v1/payments/confirm";
    private final RestClient restClient;

    @Value("${payments.toss.secret-key}")
    private String secretKey;

    public TossPaymentResponse confirm(PaymentCommand command) throws HttpStatusCodeException{
        if(secretKey == null){
            throw new IllegalStateException("Toss Secret key is not configured");
        }

        String auth = secretKey + ":";
        String encoded = Base64.getEncoder().encodeToString(auth.getBytes(StandardCharsets.UTF_8));

        return restClient.post()
                .uri(URI.create(CONFIRM_URL))
                .header(HttpHeaders.AUTHORIZATION, "Basic " + encoded) // 헤더 직접 설정
                .contentType(MediaType.APPLICATION_JSON)
                .body(Map.of( // 바디 직접 설정
                        "paymentKey", command.paymentKey(),
                        "orderId", command.orderId(),
                        "amount", command.amount()
                ))
                .retrieve()
                .body(TossPaymentResponse.class);
    }

    private HttpHeaders createHeaders(){
        HttpHeaders headers = new HttpHeaders();

        headers.setContentType(MediaType.APPLICATION_JSON);
        String auth = secretKey + ":";
        String encoded = Base64.getEncoder().encodeToString(auth.getBytes(StandardCharsets.UTF_8));
        System.out.println("Encoded: " + encoded);
        headers.set(HttpHeaders.AUTHORIZATION, "Basic " + encoded);
        return headers;
    }
}
