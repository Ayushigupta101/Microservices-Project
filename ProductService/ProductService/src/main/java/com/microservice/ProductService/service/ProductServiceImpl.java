package com.microservice.ProductService.service;

import com.microservice.ProductService.entity.Product;
import com.microservice.ProductService.exception.ProductServiceException;
import com.microservice.ProductService.model.ProductRequest;
import com.microservice.ProductService.model.ProductResponse;
import com.microservice.ProductService.repository.ProductRepository;
import lombok.extern.log4j.Log4j2;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
@Log4j2
public class ProductServiceImpl implements ProductService{

    @Autowired
    private ProductRepository productRepository;


    @Override
    public long addProduct(ProductRequest productRequest) {
        log.info("Adding Product..");

        Product product = Product.builder()
                        .productName(productRequest.getName())
                                .price(productRequest.getPrice())
                                        .quantity(productRequest.getQuantity())
                                                .build();


        productRepository.save(product);

        log.info("Product Created");

       return product.getProductId() ;
    }

    @Override
    public ProductResponse getProductById(long productId) {
        log.info("Getting product for prodcuctId{}",productId);

        Product product = productRepository.findById(productId).orElseThrow(()-> new ProductServiceException("not found" , "PRODUCT_NOT_FOUND"));

        ProductResponse productResponse = new ProductResponse();
        BeanUtils.copyProperties(product,productResponse);
        return productResponse;
    }

    @Override
    public void reduceQuantity(long productId, long quantity) {
        log.info("Reduce Quantity {} for Id: {}",productId,quantity);

        Product product = productRepository.findById(productId)
                .orElseThrow(()-> new ProductServiceException("Product with given ID not found","PRODUCT_NOT_FOUND"));

        if(product.getQuantity()<quantity){
            throw new ProductServiceException("Product does not have sufficient quantity","INSUFFICIENT_QUANTITY");
        }

        product.setQuantity(product.getQuantity()-quantity);
        productRepository.save(product);

        log.info("Product quantity updated");




    }
}
