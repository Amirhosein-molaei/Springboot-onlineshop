package com.molaei.service;

import com.molaei.data.ProductDAO;
import com.molaei.data.entities.Product;
import lombok.extern.log4j.Log4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Log4j
public class ProductServiceImpl implements ProductService{

    private static final int PAGE_ELEMENT_SIZE_ADMIN=12;

    private static final int PAGE_ELEMENT_SIZE_CUSTOMER=12;

    @Autowired
    private ProductDAO productDAO;

    @Transactional()
    @Override
    public void addProduct(Product product) {

        productDAO.save(product);

    }


    @Transactional(readOnly = true)
    @Override
    public Product getProductById(long productId) {

        return productDAO.findById(productId).orElseThrow(RuntimeException::new);
    }

    @Transactional()
    @Override
    public void updateProduct(Product product) {

        productDAO.save(product);

    }

    @Transactional()
    @Override
    public void deleteProduct(long productId) {

        productDAO.deleteById(productId);

    }

    @Transactional(readOnly = true)
    @Override
    public List<Product> getAllProductByCategory(String category) {

        return productDAO.findAllByProductCategory(category);
    }

    @Transactional(readOnly = true)
    @Override
    public List<Product> getAllProduct() {

        return (List<Product>) productDAO.findAll();
    }

    @Transactional(readOnly = true)
    @Override
    public Page<Product> getAllProduct(Integer pageNumber) {


        PageRequest pageRequest=PageRequest.of(pageNumber-1, PAGE_ELEMENT_SIZE_ADMIN);

        return productDAO.findAll(pageRequest);
    }

    @Transactional(readOnly = true)
    @Override
    public Page<Product> getAllProductByCategory(Integer pageNumber, String category) {

        Pageable pageable=createPageRequest(pageNumber-1,PAGE_ELEMENT_SIZE_CUSTOMER);

        return productDAO.findAllByProductCategory(category,pageable);
    }


    private Pageable createPageRequest(int pageNumber, int size) {
        return PageRequest.of(pageNumber,size);
    }


    @Transactional(readOnly = true)
    @Override
    public Page<Product> getAllProductByBrandOrModel(Integer pageNumber, String searchTerm, String category) {

        Pageable pageable=createPageRequest(pageNumber-1, PAGE_ELEMENT_SIZE_CUSTOMER);
        return productDAO.findAllByProductBrandOrProductModel(searchTerm, category, pageable);
    }


    @Transactional(readOnly = true)
    @Override
    public Page<Product> getAllProductByBrandOrModelOrCategory(Integer pageNumber, String searchTerm) {

        Pageable pageable=createPageRequest(pageNumber-1, PAGE_ELEMENT_SIZE_ADMIN);


        return productDAO.findAllByProductBrandOrProductModelOrProductCategory(searchTerm, pageable);
    }

    @Transactional(readOnly = true)
    @Override
    public List<Product> getAllProductByBrandOrModelOrCategory(String searchTerm) {

        return productDAO.findAllByProductBrandOrProductModelOrProductCategory(searchTerm);
    }


}
