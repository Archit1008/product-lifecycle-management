package com.prds.productmapping.DTO;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProductDto {
    Long productId;
    String sourceProductCode;
    String targetProductCode;
    String status;
    Integer version;

}

