package com.molaei.data;

import com.molaei.data.entities.Product;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import javax.persistence.EntityManager;
import javax.persistence.Lob;
import javax.persistence.PersistenceContext;
import java.sql.SQLException;
import java.util.List;

@Repository
public class ProductDAOImpl implements ProductDAO{

    @Autowired
    SessionFactory sessionFactory;

    @PersistenceContext
    EntityManager entityManager;

    public void save(Product product) {
        Session session = getSession();
        session.save(product);
        session.close();
    }

    public List<Product> findAll() {
        try(Session session = getSession()) {
            Query from_product = session.createQuery("from Product");
            List<Product> list = from_product.list();
            return list;
        }
    }

    @Override
    public void delete(Long productId) {
        Product product = entityManager.find(Product.class, productId);
        entityManager.remove(product);
        entityManager.close();
    }

    @Override
    public Product find(long productId) {
        Product product = entityManager.find(Product.class, productId);
        entityManager.close();
        return product;
    }

    @Override
    public List<Product> getAllProductByCategory(int pageNumber, String productCategory) {
        return entityManager.createQuery("FROM Product p WHERE p.productCategory = :category").setParameter("category", productCategory).getResultList();
    }

    @Override
    public void update(Product product) throws SQLException {
        entityManager.merge(product);
        entityManager.close();
    }

    private Session getSession(){
        return sessionFactory.openSession();
    }
}
