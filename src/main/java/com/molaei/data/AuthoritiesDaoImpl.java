package com.molaei.data;

import com.molaei.data.entities.Authorities;
import org.springframework.stereotype.Repository;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

@Repository
public class AuthoritiesDaoImpl implements AuthoritiesDao{

    @PersistenceContext
    EntityManager entityManager;

    @Override
    public Authorities findAuthoritiesByUsername(String username) {
        return (Authorities) entityManager.createQuery("from Authorities a where a.username := username")
                .setParameter("username", username).getSingleResult();
    }

    @Override
    public void save(Authorities authorities) {
        entityManager.persist(authorities);
        entityManager.close();
    }
}
