package com.william.customer_api.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.william.customer_api.model.Customer;

@Repository
public interface CustomerRepository extends JpaRepository<Customer, UUID> {
}
