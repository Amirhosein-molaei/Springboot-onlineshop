package com.molaei.data;

import com.molaei.data.entities.Card;
import org.springframework.stereotype.Repository;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import java.util.List;

@Repository
public class CardDAOImpl implements CardDAO{

    @PersistenceContext
    EntityManager entityManager;

    @Override
    public Card findUserByCardId(long cardId) {
        return null;
    }

    @Override
    public void save(Card card) {
        entityManager.persist(card);
        entityManager.close();
    }

    @Override
    public List<Card> findAll() {
        return null;
    }

    @Override
    public void delete(long id) {

    }

    @Override
    public Card find(long id) {
        Card card = entityManager.find(Card.class, id);
        entityManager.close();
        return card;
    }
}
