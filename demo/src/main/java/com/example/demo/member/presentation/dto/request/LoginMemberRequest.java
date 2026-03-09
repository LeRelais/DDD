package com.example.demo.member.presentation.dto.request;

import java.util.UUID;

public record LoginMemberRequest(
        String email,
        String password
) {
}
