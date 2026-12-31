package com.prds.productmapping.controller;

import com.prds.productmapping.DTO.ProductDto;
import com.prds.productmapping.Entity.ProductMapping;
import com.prds.productmapping.service.processingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@RestController
@RequestMapping("/product")
public class productController {
    @Autowired
    processingService processingService;

    @PostMapping
    public ResponseEntity<String> addProduct(@RequestBody ProductDto productDto) {
        String s = processingService.createProduct(productDto);
        return new ResponseEntity<>(s, org.springframework.http.HttpStatus.CREATED);
    }

    @PatchMapping("/{productId}/product-id")
    public ResponseEntity<String> updateProduct(@PathVariable Long productId,@RequestParam String updatesProductId) {
        String message= processingService.updateProducById(productId,updatesProductId);
        return new ResponseEntity<>(message, org.springframework.http.HttpStatus.OK);

    }
    @GetMapping("/{productId}")
    public ResponseEntity<ProductDto> getProduct(@PathVariable Long productId) {
        ProductDto productDto = processingService.getProductById(productId);
        return new ResponseEntity<>(productDto, org.springframework.http.HttpStatus.OK);
    }
    @PostMapping("/upload")
    public String uploadCsv(
            @RequestParam("file") MultipartFile file)
            throws IOException {

        return processingService.processCsv(file);
    }
    @PutMapping
    public ResponseEntity<ProductDto> updateProduct( @RequestBody ProductDto productDto) {
        ProductDto updatedProduct = processingService.updateProduct(productDto);
        return new ResponseEntity<>(updatedProduct, org.springframework.http.HttpStatus.OK);
    }
    @GetMapping("/target/{targetProductCode}")
    public ResponseEntity<?> getProductsByTargetProductCode(@PathVariable String targetProductCode) {
        try {
            return ResponseEntity.ok(processingService.getAllProductsByTargetProductCode(targetProductCode));
        } catch (RuntimeException e) {
            return ResponseEntity.status(404).body(e.getMessage());
        }
    }

}
