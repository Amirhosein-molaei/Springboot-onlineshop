package com.molaei.data;

import com.molaei.data.entities.Users;
import org.springframework.stereotype.Repository;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

@Repository
public class UsersDAOImpl implements UsersDAO{

    @PersistenceContext
    EntityManager entityManager;

    @Override
    public Users findUserByUsername(String username) {
        return (Users) entityManager.createQuery("FROM Users u WHERE u.username := username").setParameter("username", username).getSingleResult();
    }

    @Override
    public void save(Users users) {
        entityManager.persist(users);
        entityManager.close();
    }
}
