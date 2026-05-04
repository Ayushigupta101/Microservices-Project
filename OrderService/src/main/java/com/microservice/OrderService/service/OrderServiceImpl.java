package com.microservice.OrderService.service;

import com.microservice.OrderService.entity.OrderEntity;
import com.microservice.OrderService.external.client.ProductService;
import com.microservice.OrderService.model.OrderRequest;
import com.microservice.OrderService.repository.OrderRepository;
import lombok.extern.log4j.Log4j2;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.Instant;

@Service
@Log4j2
public class OrderServiceImpl implements OrderService {

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private ProductService productService;


    @Override
    public long placeOrder(OrderRequest orderRequest) {

        log.info("Placing Order Request :{}",orderRequest);

        productService.reduceQuantity(orderRequest.getProductId(),orderRequest.getQuantity());

        log.info("Order created with status CREATED");

        OrderEntity order = OrderEntity.builder()
                .productId(orderRequest.getProductId())
                .amount(orderRequest.getTotalAmount())
                .orderStatus("Created")
                .orderDate(Instant.now())
                .quantity(orderRequest.getQuantity())
                .build();

        order = orderRepository.save(order);

        log.info("Order Placed Successfully with OrderId:{}",order.getId());

        return order.getId();
    }
}
