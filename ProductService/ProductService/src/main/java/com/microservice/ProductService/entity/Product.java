package com.microservice.ProductService.entity;


import jakarta.persistence.*;
import lombok.*;

@Entity

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder

public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private long productId;

    @Column(name = "ProductName")
    private String productName;
    @Column(name = "Quantity")
    private long quantity;
    @Column(name = "Price")
    private long price;

}
