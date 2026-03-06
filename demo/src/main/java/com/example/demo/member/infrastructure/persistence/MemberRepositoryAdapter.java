package com.example.demo.member.infrastructure.persistence;

import com.example.demo.member.domain.model.Member;
import com.example.demo.member.domain.repository.MemberRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@RequiredArgsConstructor
public class MemberRepositoryAdapter implements MemberRepository {

    public final MemberJpaRepository memberJpaRepository;

    @Override
    public Member save(Member member) {
        return memberJpaRepository.save(member);
    }

    @Override
    public List<Member> getAll() {
        return memberJpaRepository.findAll();
    }

    @Override
    public Member findByPhone(String phone) {
        return memberJpaRepository.findByPhone(phone);
    }

    @Override
    public Member findByEmail(String email) {
        return memberJpaRepository.findByEmail(email);
    }
}
