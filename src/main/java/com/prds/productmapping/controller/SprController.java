package com.prds.productmapping.controller;

import com.prds.productmapping.DTO.SystematicProductReiviewDTO;
import com.prds.productmapping.repository.ProductRepository;
import com.prds.productmapping.service.SprProcessingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/spr")
public class SprController {
    @Autowired
    SprProcessingService sprProcessingService;

    @PostMapping
    public void saveSpr(@RequestBody SystematicProductReiviewDTO spr) {
        sprProcessingService.saveSpr(spr);
    }
    @GetMapping
    public List<SystematicProductReiviewDTO> getSpr(){
        return sprProcessingService.getSpr();
    }
    @GetMapping("/{sprId}")
    public SystematicProductReiviewDTO getSprById(@PathVariable String sprId) {
        return sprProcessingService.getSprById(sprId);
    }

    @PutMapping
    public String updateSpr(@RequestBody SystematicProductReiviewDTO spr) {
        return sprProcessingService.updateSpr(spr);
    }

    @PatchMapping("/{sprId}/status")
    public String updateSprStatus(@PathVariable String sprId, @RequestParam String status) {
        return sprProcessingService.updateSprStatus(sprId, status);
    }





}
