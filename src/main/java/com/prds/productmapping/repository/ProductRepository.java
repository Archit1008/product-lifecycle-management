package com.prds.productmapping.repository;

import com.prds.productmapping.Entity.ProductMapping;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
@Repository
public interface ProductRepository extends JpaRepository<ProductMapping,Long> {
    Optional<ProductMapping> findBySourceProductCode(String sourceProductCode);
    Optional<List<ProductMapping>> findByTargetProductCode(String targetProductCode);
}
