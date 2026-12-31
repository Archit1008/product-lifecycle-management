package com.prds.productmapping.service;

import com.prds.productmapping.Entity.ProductMapping;
import com.prds.productmapping.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.*;

@Service
public class FilterService {
    private ProductRepository productRepository;

    public FilterService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public List<Long> getProductIdsByStatus(List<ProductMapping> productMappings) {
        List<Long> productIds = productMappings.stream().filter(product -> "active".equalsIgnoreCase(product.getStatus())).map(ProductMapping::getProductId).collect(Collectors.toList());

        return productIds;
    }

}
