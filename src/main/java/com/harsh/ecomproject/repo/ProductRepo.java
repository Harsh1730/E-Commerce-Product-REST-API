package com.harsh.ecomproject.repo;

import com.harsh.ecomproject.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductRepo extends JpaRepository<Product, Integer> {
    @Query("""
                SELECT p FROM Product p
                WHERE
                    LOWER(p.name) LIKE LOWER(CONCAT('%', :keyword, '%'))
                    OR LOWER(p.brand) LIKE LOWER(CONCAT('%', :keyword, '%'))
                    OR LOWER(p.category) LIKE LOWER(CONCAT('%', :keyword, '%'))
                    OR CAST(p.price AS string) LIKE CONCAT('%', :keyword, '%')
                    OR CAST(p.quantity AS string) LIKE CONCAT('%', :keyword, '%')
                    OR CAST(p.available AS string) LIKE CONCAT('%', :keyword, '%')
            """)
    public List<Product> searchProduct(String keyWord);
}

