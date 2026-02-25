package com.orderhub.monolith.repository;

import com.orderhub.monolith.domain.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order, String> {
}
