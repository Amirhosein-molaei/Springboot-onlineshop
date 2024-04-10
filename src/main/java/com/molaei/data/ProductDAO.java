package com.molaei.data;

import com.molaei.data.entities.Product;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductDAO extends JpaRepository<Product, Long> {

    List<Product> findAllByProductCategory(String productCategory);

    Page<Product> findAllByProductCategory(String category, Pageable pageable);

    @Query("SELECT p FROM Product p WHERE p.productCategory = :category AND p.productModel LIKE %:searchTerm% OR p.productCategory = :category AND p.productBrand LIKE %:searchTerm%")
    Page<Product> findAllByProductBrandOrProductModel(@Param("searchTerm") String searchTerm, @Param("category") String categoty, Pageable pageable);

    @Query("SELECT p FROM Product p WHERE p.productBrand LIKE %:searchTerm% OR p.productModel LIKE %:searchTerm% OR p.productCategory LIKE %:searchTerm%")
    Page<Product> findAllByProductBrandOrProductModelOrProductCategory(@Param("searchTerm") String searchTerm, Pageable pageable);

    @Query("SELECT p FROM Product p WHERE p.productBrand = :searchTerm OR p.productModel LIKE %:searchTerm% OR p.productCategory LIKE %:searchTerm%")
    List<Product> findAllByProductBrandOrProductModelOrProductCategory(@Param("searchTerm") String searchTerm);
}
