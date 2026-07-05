package com.mobile.api.domain.member.entity;

import com.mobile.api.domain.member.service.MemberService;
import com.mobile.api.global.common.context.ContextHolder;
import jakarta.persistence.PrePersist;
import org.springframework.stereotype.Component;

@Component
public class MemberListener {

    @PrePersist
    public void generateMemberNo(Member member) {

        if (member.getMemberNo() == null) {
            MemberService service = ContextHolder.getBean(MemberService.class);
            member.setMemberNo(service.nextMemberNo());
        }
    }
}
