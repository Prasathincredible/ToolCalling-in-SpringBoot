package com.telusko.SpringAIProject.service;

import com.telusko.SpringAIProject.repository.ProductRepository;


import org.springframework.stereotype.Service;

@Service
public class ProductService {

    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository)
    {
        this.productRepository=productRepository;
    }



}

