package com.example.demo.member.presentation.controller;

import com.example.demo.member.application.usecase.MemberUseCase;
import com.example.demo.member.presentation.dto.request.CreateMemberRequest;
import com.example.demo.member.presentation.dto.request.LoginMemberRequest;
import com.example.demo.member.presentation.dto.response.MemberAdminResponse;
import com.example.demo.member.presentation.dto.response.MemberResponse;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/auth/members")
@Tag(name = "Member", description = "사용자 CRUD API")
@RequiredArgsConstructor
public class MemberController {
    public final MemberUseCase memberUseCase;

    @GetMapping("/getAll")
    public ResponseEntity<List<MemberResponse>> getAll(){
        return ResponseEntity.status(HttpStatus.OK).body(memberUseCase.getAll());
    }

    @GetMapping("/getAdminAll")
    public ResponseEntity<List<MemberAdminResponse>> getAdminAll(){
        return ResponseEntity.status(HttpStatus.OK).body(memberUseCase.getAdminAll());
    }

    @PostMapping
    public ResponseEntity<MemberResponse> create(
            @Parameter(description = "요청자 UUID")
            @RequestHeader("X-Actor-Id") UUID actorId,
            @Valid @RequestBody CreateMemberRequest request){
        MemberResponse response = memberUseCase.save(request, actorId);
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @PostMapping("login")
    public ResponseEntity<Boolean> login(@RequestBody LoginMemberRequest request){
        return ResponseEntity.status(HttpStatus.OK).body(memberUseCase.login(request));
    }
}
