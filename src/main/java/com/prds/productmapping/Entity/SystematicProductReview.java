package com.prds.productmapping.Entity;

import jakarta.persistence.*;
import lombok.*;
import java.util.*;

@Entity
@Table(name = "systematic_product_review")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SystematicProductReview {

    @Id
    @Column(name = "spr_id")
    private String sprId;

    @Column(name = "spr_name")
    private String sprName;

    @Column(name = "status")
    private String status;

    @Column(name = "product_id")
    private List<Long> productIds;
}