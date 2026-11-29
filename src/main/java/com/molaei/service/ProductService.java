package com.molaei.service;

import com.molaei.data.entities.Product;
import com.molaei.models.ProductDTO;
import org.springframework.data.domain.Page;

import java.sql.SQLException;
import java.util.List;

public interface ProductService {

    void addProduct(Product product);

    Page<Product> getAllProduct(Integer pageNumber);

    List<Product> getAllProduct();

    Product getProductById(long productId);

    void updateProduct(Product product);

    void deleteProduct(long productId);

    List<Product> getAllProductByCategory(String category);

    Page<Product> getAllProductByCategory(Integer pageNumber, String category);

    Page<Product> getAllProductByBrandOrModel(Integer pageNumber, String searchTerm, String category);

    Page<Product> getAllProductByBrandOrModelOrCategory(Integer pageNumber, String searchTerm);

    public List<Product> getAllProductByBrandOrModelOrCategory(String searchTerm);
}
