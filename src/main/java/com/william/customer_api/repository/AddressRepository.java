package com.william.customer_api.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.william.customer_api.model.Address;

@Repository
public interface AddressRepository extends JpaRepository<Address, String> {
}
