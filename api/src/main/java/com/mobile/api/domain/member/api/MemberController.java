package com.mobile.api.domain.member.api;

import com.mobile.api.domain.member.dto.request.LoginRequest;
import com.mobile.api.global.common.dto.response.ResponseHandler;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping(value = "/member")
public class MemberController {

    @PostMapping("/login")
    public ResponseEntity<?> authLogin(@RequestBody @Valid LoginRequest loginRequest) {
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(ResponseHandler.builder()
                .status(HttpStatus.UNAUTHORIZED.value())
                .message("아이디 또는 비밀번호가 틀렸습니다.")
                .build());
    }
}
