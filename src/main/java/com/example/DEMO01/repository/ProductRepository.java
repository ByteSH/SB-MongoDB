package com.example.DEMO01.repository;

import com.example.DEMO01.entity.Product;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface ProductRepository extends MongoRepository<Product, String> {
}
