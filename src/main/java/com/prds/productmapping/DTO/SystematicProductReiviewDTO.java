package com.prds.productmapping.DTO;

import lombok.*;

import java.util.List;
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SystematicProductReiviewDTO {

    private String sprId;

    private String sprName;

    private List<Long> productIds;

    private String status;
}
