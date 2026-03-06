package com.example.demo.member.presentation.dto.request;

import java.util.UUID;

public record CreateMemberRequest(
        UUID userId,
        String email,
        String name,
        String password,
        String address,
        String phone
) {
}
