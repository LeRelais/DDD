package com.example.demo.member.presentation.dto.response;

import java.time.LocalDateTime;
import java.util.UUID;

public record MemberAdminResponse(
        UUID id,
        String name,
        String address,
        String phone,
        String status,
        UUID regId,
        UUID modifyId,
        LocalDateTime regDt,
        LocalDateTime modifyDt,
        String flag
) {
}
