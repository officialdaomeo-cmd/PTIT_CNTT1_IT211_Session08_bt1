package org.example.b1.repository;

import jakarta.transaction.Transactional;
import org.example.b1.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface ProductRepository extends JpaRepository<Product, Long> {
    @Modifying
    @Transactional
    @Query("update Product p set p.quantity = p.quantity + :quantity where p.name=:name")
    int updateQuantity(@Param("name") String name, @Param("quantity") Integer quantity);
    @Modifying
    @Transactional
    @Query("""
        UPDATE Product p
        SET p.quantity = p.quantity - :quantity
        WHERE p.sku = :sku
        AND p.quantity >= :quantity
    """)
    int stockOut(
            @Param("sku") String sku,
            @Param("quantity") Integer quantity
    );
}
