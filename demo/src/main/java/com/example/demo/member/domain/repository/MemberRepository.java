package com.example.demo.member.domain.repository;

import com.example.demo.member.domain.model.Member;

import java.util.List;
import java.util.UUID;

public interface MemberRepository {
    Member save(Member member);
    List<Member> getAll();
    Member findByPhone(String phone);
    Member findByEmail(String email);
}
