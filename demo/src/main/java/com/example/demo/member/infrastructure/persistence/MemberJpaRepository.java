package com.example.demo.member.infrastructure.persistence;

import com.example.demo.member.domain.model.Member;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface MemberJpaRepository extends JpaRepository<Member, UUID> {
    Member findByPhone(String phone);
    Member findByEmail(String email);
}
