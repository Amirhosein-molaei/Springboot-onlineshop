package com.molaei.service;

import com.molaei.data.ProductDAO;
import com.molaei.data.entities.Product;
import com.molaei.models.ProductDTO;
import lombok.extern.log4j.Log4j;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.sql.SQLException;
import java.util.List;

@Transactional
@Service
@Log4j
public class ProductServiceImpl implements ProductService{

    @Autowired
    ProductDAO productDAO;

    @Autowired
    ModelMapper mapper;

    public void save(Product product) {
        productDAO.save(product);
    }

    public List<Product> findAll() {
        List<Product> products = productDAO.findAll();
        return products;
    }

    @Override
    public void delete(Long id) {
        log.info("in delete method of ProductDAO class with id :" + id);
        productDAO.delete(id);
    }

    @Override
    public List<Product> getAllProductsByBrandOrModelOrCategory(Integer pageNumber, String searchTerm) {
        return null;
    }

    @Override
    public List<Product> getAllProductByCategory(int pageNumber, String productCategory) {
        return productDAO.getAllProductByCategory(pageNumber, productCategory);
    }

    @Override
    public List<Product> getAllProductByBrandOrModel(int pageNumber, String searchTerm, String productCategory) {
        return null;
    }

    @Override
    public List<Product> getAllProductByBrandOrModelOrCategory(Integer pageNumber, String searchTerm) {
        return null;
    }

    @Override
    public Product find(long productId) {
        return productDAO.find(productId);
    }

    @Override
    public void update(Product product) throws SQLException {
        productDAO.update(product);
    }
}
