package com.example.demo.member.application.usecase;

import com.example.demo.member.domain.model.Member;
import com.example.demo.member.presentation.dto.request.CreateMemberRequest;
import com.example.demo.member.presentation.dto.request.UpdateMemberRequest;
import com.example.demo.member.presentation.dto.response.MemberAdminResponse;
import com.example.demo.member.presentation.dto.response.MemberResponse;

import java.util.List;
import java.util.UUID;

public interface MemberUseCase {
    MemberResponse create(CreateMemberRequest request, UUID actorId);

    Member update(UUID memberId, UpdateMemberRequest request, UUID actorId);

    Member getById(UUID memberId);

    List<MemberResponse> getAll();

    List<MemberAdminResponse> getAdminAll();

//    MemberResponse save(CreateMemberRequest request);

    void delete(UUID memberId);
}
