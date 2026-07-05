package com.mobile.api.domain.member.service;

import com.mobile.api.domain.member.repository.MemberRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class MemberService {

    private final MemberRepository memberRepository;

    @Transactional
    public String nextMemberNo() {
        long count = memberRepository.count();
        return "MB" + String.format("%08d", count + 1);
    }
}
