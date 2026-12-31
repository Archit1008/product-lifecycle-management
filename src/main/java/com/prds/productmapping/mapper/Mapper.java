package com.prds.productmapping.mapper;

import com.prds.productmapping.DTO.ProductDto;
import com.prds.productmapping.DTO.SystematicProductReiviewDTO;
import com.prds.productmapping.Entity.ProductMapping;

public class Mapper {
    public ProductMapping toEntity(ProductDto productDto) {
        return ProductMapping.builder().productId(productDto.getProductId()).sourceProductCode(productDto.getSourceProductCode())
                .targetProductCode(productDto.getTargetProductCode())
                .status(productDto.getStatus())
                .version(productDto.getVersion())
                .build();
    }
    public ProductDto toDto(ProductMapping productEntity) {
        return ProductDto.builder().productId(productEntity.getProductId()).sourceProductCode(productEntity.getSourceProductCode())

                .sourceProductCode(productEntity.getSourceProductCode())
                .targetProductCode(productEntity.getTargetProductCode())
                .status(productEntity.getStatus())
                .version(productEntity.getVersion())
                .build();
    }
}
