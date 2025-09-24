package Luuloneranger.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import Luuloneranger.entity.Product;

public interface ProductRepository extends JpaRepository<Product, Long> {
    @Query("select p from Product p join p.categories c where c.id = :categoryId")
    List<Product> findByCategoryId(@Param("categoryId") Long categoryId);
}