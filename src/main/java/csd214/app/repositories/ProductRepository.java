package csd214.app.repositories;

import csd214.app.entities.ProductEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<ProductEntity, Long> {

    // Spring Data JPA automatically implements these methods!
    List<ProductEntity> findByPriceLessThan(double price);

    List<ProductEntity> findByNameContainingIgnoreCase(String name);
}