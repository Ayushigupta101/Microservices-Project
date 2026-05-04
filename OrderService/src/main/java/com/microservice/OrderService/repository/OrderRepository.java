package com.microservice.OrderService.repository;

import com.microservice.OrderService.entity.OrderEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository

public interface OrderRepository extends JpaRepository<OrderEntity,Long> {
}
