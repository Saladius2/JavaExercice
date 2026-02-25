package com.orderhub.monolith.repository;

import com.orderhub.monolith.domain.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerRepository extends JpaRepository<Customer, String> {
}
