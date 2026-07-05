package com.mobile.api.domain.member.service;

import com.mobile.api.domain.member.repository.AddressRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class AddressService {

    private final AddressRepository addressRepository;

    @Transactional
    public String nextAddressNo() {
        long count = addressRepository.count();
        return "AD" + String.format("%08d", count + 1);
    }
}
