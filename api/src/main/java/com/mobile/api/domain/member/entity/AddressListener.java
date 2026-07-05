package com.mobile.api.domain.member.entity;

import com.mobile.api.domain.member.service.AddressService;
import com.mobile.api.global.common.context.ContextHolder;
import jakarta.persistence.PrePersist;
import org.springframework.stereotype.Component;

@Component
public class AddressListener {

    @PrePersist
    public void generateAddressNo(Address address) {

        if (address.getAddressNo() == null) {
            AddressService service = ContextHolder.getBean(AddressService.class);
            address.setAddressNo(service.nextAddressNo());
        }
    }
}
