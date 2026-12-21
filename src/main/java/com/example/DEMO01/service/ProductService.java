package com.example.DEMO01.service;

import com.example.DEMO01.dto.ProductPatchRequest;
import com.example.DEMO01.dto.ProductRequest;
import com.example.DEMO01.dto.ProductResponse;
import com.example.DEMO01.entity.Product;
import com.example.DEMO01.exception.ProductNotFoundException;
import com.example.DEMO01.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;

    public List<ProductResponse> getAllProducts(){
        return productRepository.findAll()
                .stream()
                .map(this::toResponse)
                .toList();
    }


    public ProductResponse getProductById(String id) {
        return toResponse(productRepository.findById(id)
                .orElseThrow( () -> new ProductNotFoundException(id)));
    }


    public ProductResponse createProduct(ProductRequest productRequest){

        Product product = Product.builder()
                .name(productRequest.name())
                .price(productRequest.price())
                .quantity(productRequest.quantity())
                .build();

        Product saved = productRepository.save(product);
        return toResponse(saved);
    }


    public void deleteById(String id){
        if (!productRepository.existsById(id)) {
            throw new ProductNotFoundException(id);
        }
        productRepository.deleteById(id);
    }

    public ProductResponse patchProduct(String id, ProductPatchRequest request) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new ProductNotFoundException(id));

        if (request.name() != null) {
            product.setName(request.name());
        }
        if (request.price() != null) {
            product.setPrice(request.price());
        }
        if (request.quantity() != null) {
            product.setQuantity(request.quantity());
        }

        Product saved = productRepository.save(product);
        return toResponse(saved);
    }

    public ProductResponse toResponse(Product product){
        return new ProductResponse(
                product.getId(),
                product.getName(),
                product.getPrice(),
                product.getQuantity()
        );
    }
}
