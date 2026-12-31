package com.prds.productmapping.Entity;

import com.prds.productmapping.DTO.Status;
import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Table(name="Product")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
public class ProductMapping{
    @Id
    @Column(name="productId")
    private Long productId;
    @Column(name="targetProductCode")
    private String targetProductCode;

    @Column(name="sourceProductCode")
    private String sourceProductCode;

    @Column(name = "status")
    private String status;

    @Column(name = "version")
    private Integer version;

}
