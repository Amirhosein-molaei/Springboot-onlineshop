package com.molaei.service;

import com.molaei.data.entities.Product;
import com.molaei.models.ProductDTO;

import java.util.List;

public interface ProductService {
    void save(Product product);

    List<Product> findAll();

    void delete(Long id);

    List<Product> getAllProductsByBrandOrModelOrCategory(String searchTerm);

    Product find(long productId);
}
