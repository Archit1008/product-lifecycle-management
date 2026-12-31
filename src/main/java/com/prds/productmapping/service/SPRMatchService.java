package com.prds.productmapping.service;

import com.prds.productmapping.DTO.ProductDto;
import com.prds.productmapping.Entity.ProductMapping;
import com.prds.productmapping.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SPRMatchService {
    private ProductRepository productRepository;

    public SPRMatchService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }
    public List<ProductMapping> getProductById(List<Long>productIds){
        List<ProductMapping>productMappings=productRepository.findAllById(productIds);
        return productMappings;
    }
}
