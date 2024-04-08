package com.molaei.service;

import com.molaei.data.entities.Product;
import com.molaei.models.ProductDTO;

import java.sql.SQLException;
import java.util.List;

public interface ProductService {
    void save(Product product);

    List<Product> findAll();

    void delete(Long id);

    List<Product> getAllProductsByBrandOrModelOrCategory(Integer pageNumber, String searchTerm);

    List<Product> getAllProductByCategory(int pageNumber, String productCategory);

    List<Product> getAllProductByBrandOrModel(int pageNumber, String searchTerm, String productCategory);

    List<Product> getAllProductByBrandOrModelOrCategory(Integer pageNumber, String searchTerm);

    Product find(long productId);

    void update(Product product) throws SQLException;
}
