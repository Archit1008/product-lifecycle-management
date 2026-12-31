package com.prds.productmapping.mapper;

import com.prds.productmapping.DTO.SystematicProductReiviewDTO;
import com.prds.productmapping.Entity.SystematicProductReview;

public class SPRMapper {
    public SystematicProductReview toEntity(SystematicProductReiviewDTO sprDto){
        return SystematicProductReview.builder().productIds(sprDto.getProductIds()).sprId(sprDto.getSprId())
                .sprName(sprDto.getSprName())
                .status(sprDto.getStatus())
                .build();
    }
    public SystematicProductReiviewDTO toDto(SystematicProductReview sprEntity){
        return SystematicProductReiviewDTO.builder().productIds(sprEntity.getProductIds()).sprId(sprEntity.getSprId())
                .sprName(sprEntity.getSprName())
                .status(sprEntity.getStatus())
                .build();
    }

    public SystematicProductReiviewDTO toDTO(SystematicProductReview sprEntity) {
        return SystematicProductReiviewDTO.builder().productIds(sprEntity.getProductIds()).sprId(sprEntity.getSprId())
                .sprName(sprEntity.getSprName())
                .status(sprEntity.getStatus())
                .build();
    }
}
