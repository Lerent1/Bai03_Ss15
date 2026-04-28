package org.example.bai03_ss15.repository;

import org.example.bai03_ss15.model.Order;
import org.springframework.data.domain.*;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order, Long> {

    Page<Order> findByUserIdAndStatus(Long userId, String status, Pageable pageable);

    Page<Order> findByUserId(Long userId, Pageable pageable);
}
