package com.prds.productmapping.service;

import com.prds.productmapping.DTO.ProductDto;
import com.prds.productmapping.DTO.Status;

import com.prds.productmapping.Entity.*;
import com.prds.productmapping.mapper.Mapper;
import com.prds.productmapping.repository.ProductRepository;
import com.prds.productmapping.repository.SprRepository;
import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVParser;
import org.apache.commons.csv.CSVRecord;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.io.InputStreamReader;
import java.io.Reader;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class processingService {
    public processingService() {}
@Autowired
ProductRepository productRepository;
    @Autowired
    public SprRepository sprRepository;
    public ProductDto updateProduct(ProductDto productDto){
        if(productDto.getSourceProductCode()==null || productDto.getTargetProductCode()==null){
            throw new RuntimeException("sourceProductCode and targetProductCode are mandatory");
        }
        ProductMapping mapping=productRepository.findBySourceProductCode(productDto.getSourceProductCode()).orElse(new ProductMapping());
        boolean isNew= mapping.getSourceProductCode()!=null;
        mapping.setSourceProductCode(productDto.getSourceProductCode());
        mapping.setTargetProductCode(productDto.getTargetProductCode());
        mapping.setStatus(productDto.getStatus());
        mapping.setVersion(isNew?1: mapping.getVersion()+1);
        ProductMapping getUpdatedProduct=productRepository.save(mapping);
        Mapper mapper=new Mapper();

        return mapper.toDto(getUpdatedProduct);
    }
    public String createProduct(ProductDto productDto){
        Mapper map=new Mapper();
        productDto.setVersion(1);
        System.out.println("productDto.getVersion() = " + productDto.getVersion());
        ProductMapping productEntity=map.toEntity(productDto);
        productRepository.save(productEntity);
         return "successfully saved product";
    }

    public ProductDto getProductById(Long productId){
      ProductMapping productEntity=productRepository.findById(productId).orElseThrow(()->new RuntimeException("product not found"));
        Mapper map=new Mapper();
        ProductDto productDto=map.toDto(productEntity);
        return productDto;
    }
    public String updateProducById(Long productId, String updatesProductId){
        Optional<ProductMapping> productEntity=productRepository.findById(productId);
        if(productEntity.isPresent()){
            ProductMapping product=productEntity.get();
            product.setTargetProductCode(updatesProductId);
            productRepository.save(product);
            return "successfully updated product";
        }
        else{
            throw new RuntimeException("product not found");
        }
    }
    public List<ProductDto> getAllProductsByTargetProductCode(String targetProductCode){
        List<ProductMapping> productEntities=productRepository.findByTargetProductCode(targetProductCode).orElseThrow(()->new RuntimeException("product not found"));
        Mapper map=new Mapper();
        List<ProductDto> productDtos=new ArrayList<>();
        for(ProductMapping entity:productEntities){
            productDtos.add(map.toDto(entity));
        }
        return productDtos;
    }
    public String processCsv(MultipartFile file) throws IOException {

        List<ProductMapping> entities = new ArrayList<>();
        List<String> errors = new ArrayList<>();

        try (
                Reader reader =
                        new InputStreamReader(file.getInputStream());

                CSVParser csvParser =
                        new CSVParser(
                                reader,
                                CSVFormat.DEFAULT.builder()
                                        .setHeader()
                                        .setSkipHeaderRecord(true)
                                        .build())
        ) {

            Mapper mapper = new Mapper();

            int rowNumber = 1;

            for (CSVRecord record : csvParser) {

                try {

                    ProductDto dto = new ProductDto();
                    dto.setProductId(Long.parseLong(record.get("productId"))); // Will be set by the repository

                    dto.setSourceProductCode(
                            record.get("sourceProductCode"));

                    dto.setTargetProductCode(
                            record.get("targetProductCode"));

                    dto.setStatus(
                            record.get("status"));
                    dto.setVersion(Integer.parseInt(record.get("version")));




                    entities.add(
                            mapper.toEntity(dto));

                } catch (Exception e) {

                    errors.add(
                            "Row " + rowNumber +
                                    " : " + e.getMessage());
                }

                rowNumber++;
            }

        }


        productRepository.saveAll(entities);

        return "Success Records = "
                + entities.size()
                + ", Failed Records = "
                + errors.size()
                + ", Errors = "
                + errors;
    }

}
