package com.molaei.data;

import com.molaei.data.entities.Product;

import java.sql.SQLException;
import java.util.List;

public interface ProductDAO {
    void save(Product product);

    List<Product> findAll();

    void delete(Long id);

    Product find(long productId);

    List<Product> getAllProductByCategory(int pageNumber, String productCategory);

    void update(Product product) throws SQLException;
}
