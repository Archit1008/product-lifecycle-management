package com.prds.productmapping.Entity;

import jakarta.persistence.*;
import lombok.*;

@Table(name="ProductMapping")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
public class TargetProduct {
    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private Long id;
    private String productCode;
}
