package com.prds.productmapping.service;

import com.prds.productmapping.DTO.SystematicProductReiviewDTO;
import com.prds.productmapping.Entity.ProductMapping;
import com.prds.productmapping.Entity.SystematicProductReview;

import com.prds.productmapping.mapper.SPRMapper;
import com.prds.productmapping.repository.ProductRepository;
import com.prds.productmapping.repository.SprRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.jpa.repository.support.SimpleJpaRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class SprProcessingService {
    @Autowired
    SprRepository sprRepository;
    @Autowired
    ProductRepository productRepository;
    @Autowired
    SPRMatchService sprMatchService;
    @Autowired
    FilterService filterService;
    SPRMapper mapper = new SPRMapper();

    public void saveSpr(SystematicProductReiviewDTO spr) {
        SystematicProductReview sprEntity = mapper.toEntity(spr);
        List<Long> productIds = spr.getProductIds();
        for (Long productId : productIds) {
            if (!productRepository.existsById(productId)) {
                throw new RuntimeException("Product with ID " + productId + " does not exist.");
            }
        }
        List<ProductMapping> productMappings = sprMatchService.getProductById(spr.getProductIds());
         List<Long>ProductIds=filterService.getProductIdsByStatus(productMappings);
         sprEntity.setProductIds(ProductIds);
        sprRepository.save(sprEntity);
    }

    public List<SystematicProductReiviewDTO> getSpr() {
        List<SystematicProductReview> sprEntities = sprRepository.findAll();
        List<SystematicProductReiviewDTO> sprDTO = new ArrayList<SystematicProductReiviewDTO>();
        for (SystematicProductReview sprEntity : sprEntities) {
            sprDTO.add(mapper.toDTO(sprEntity));

        }
        return sprDTO;
    }


    public SystematicProductReiviewDTO getSprById(String sprId) {

        SystematicProductReview sprEntity = sprRepository.findById(sprId).orElse(null);
        if (sprEntity != null) {
            return mapper.toDTO(sprEntity);
        }
        return null;
    }

    public String updateSpr(SystematicProductReiviewDTO spr) {
        SystematicProductReview existingSpr = sprRepository.findById(spr.getSprId()).orElse(null);
        if (existingSpr != null) {
            existingSpr.setProductIds(spr.getProductIds());
            existingSpr.setSprName(spr.getSprName());
            existingSpr.setStatus(spr.getStatus());
            sprRepository.save(existingSpr);
            return "SPR updated successfully.";
        } else {
            return "SPR not found.";
        }
    }

    public String updateSprStatus(String sprId, String status) {
        SystematicProductReview existingSpr = sprRepository.findById(sprId).orElse(null);
        if (existingSpr != null) {
            existingSpr.setStatus(status);
            sprRepository.save(existingSpr);
            return "SPR status updated successfully.";
        } else {
            return "SPR not found.";
        }
    }
}

