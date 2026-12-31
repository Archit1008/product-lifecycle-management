package com.prds.productmapping.repository;
import com.prds.productmapping.Entity.SystematicProductReview;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SprRepository extends JpaRepository<SystematicProductReview,String> {

}
