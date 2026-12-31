package com.prds.productmapping.Entity;

import jakarta.persistence.*;
import lombok.*;

@Table(name="source_product")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
public class SourceProduct {
    @Id
    @GeneratedValue (strategy= GenerationType.IDENTITY)
    private Long id;
    private String productCode;
}
