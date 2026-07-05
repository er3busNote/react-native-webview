package com.mobile.api.domain.member.repository;

import com.mobile.api.domain.member.entity.Address;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AddressRepository extends JpaRepository<Address, String> {
}
