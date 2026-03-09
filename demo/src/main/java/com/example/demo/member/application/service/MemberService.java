package com.example.demo.member.application.service;

import com.example.demo.member.application.exception.AlreadyExistException;
import com.example.demo.member.application.usecase.MemberUseCase;
import com.example.demo.member.domain.model.Member;
import com.example.demo.member.domain.repository.MemberRepository;
import com.example.demo.member.presentation.dto.request.CreateMemberRequest;
import com.example.demo.member.presentation.dto.request.LoginMemberRequest;
import com.example.demo.member.presentation.dto.request.UpdateMemberRequest;
import com.example.demo.member.presentation.dto.response.MemberAdminResponse;
import com.example.demo.member.presentation.dto.response.MemberResponse;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.security.SecureRandom;
import java.util.Base64;
import java.util.Date;
import java.util.List;
import java.util.UUID;

@Service
@Transactional(readOnly = true)
@RequiredArgsConstructor
public class MemberService implements MemberUseCase {
    public final MemberRepository memberRepository;
    public final PasswordEncoder encoder = new BCryptPasswordEncoder();
    @Override
    @Transactional
    public MemberResponse save(CreateMemberRequest request, UUID actorId) {
        if (memberRepository.findByEmail(request.email()) != null) {
            throw new AlreadyExistException("이미 가입된 이메일입니다: " + request.email());
        }
        else if (memberRepository.findByPhone(request.phone()) != null) {
            throw new AlreadyExistException("이미 가입된 핸드폰입니다: " + request.email());
        }
        SecureRandom random = new SecureRandom();
        byte[] saltkey = random.generateSeed(14);

        Member member = Member.create(
                request.email(),
                request.name(),
                request.password(),
                request.address(),
                request.phone()
        );



        member.setSaltKey(Base64.getEncoder().encodeToString(saltkey));
        member.setPassword(encoder.encode(request.password()+member.getSaltKey()));

        memberRepository.save(member);

        return new MemberResponse(
                member.getId(),
                member.getName(),
                member.getAddress()
        );
    }

    @Override
    public Member update(UUID memberId, UpdateMemberRequest request, UUID actorId) {
        return null;
    }

    @Override
    public Member getById(UUID memberId) {
        return null;
    }

    @Override
    public List<MemberResponse> getAll() {
        return memberRepository.getAll().stream().map(this::changeMemberResponseType).toList();
    }

    @Override
    public List<MemberAdminResponse> getAdminAll() {
        return memberRepository.getAll().stream().map(this::changeMemberAdminResponseType).toList();
    }

    @Override
    public void delete(UUID memberId) {

    }

    @Override
    public Boolean login(LoginMemberRequest request) {
        Member member = memberRepository.findByEmail(request.email());
        if(encoder.matches(request.password() + member.getSaltKey(), member.getPassword())){
            return true;
        }
        return false;
    }

    private MemberResponse changeMemberResponseType(Member member){
        return new MemberResponse(
          member.getId(),
          member.getName(),
          member.getAddress()
        );
    }

    private MemberAdminResponse changeMemberAdminResponseType(Member member){
        return new MemberAdminResponse(
                member.getId(),
                member.getName(),
                member.getAddress(),
                member.getPhone(),
                member.getStatus(),
                member.getRegId(),
                member.getModifyId(),
                member.getRegDt(),
                member.getModifyDt(),
                member.getFlag()
        );
    }
}
