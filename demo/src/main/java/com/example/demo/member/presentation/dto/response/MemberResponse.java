package com.example.demo.member.presentation.dto.response;

import java.util.UUID;

public record MemberResponse(
        UUID id,
        String name,
        String address
) {
}
