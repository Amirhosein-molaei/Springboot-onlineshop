package com.molaei.data;

import com.molaei.data.entities.Card;
import com.molaei.data.entities.CardItem;
import com.molaei.data.entities.Product;
import org.springframework.stereotype.Repository;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import java.util.List;

@Repository
public class CardItemDAOImpl implements CardItemDAO{

    @PersistenceContext
    EntityManager entityManager;

    @Override
    public List<CardItem> findUserByProduct(Product product) {
        List<CardItem> cardItems = entityManager.createQuery("from CardItem c WHERE c.product := product").setParameter("product", product).getResultList();
        entityManager.close();
        return cardItems;
    }

    @Override
    public void save(CardItem cardItem) {
        entityManager.merge(cardItem);
        entityManager.close();
    }

    @Override
    public void removeByCart(Card cart) {
        //TODO
    }

    @Override
    public List<CardItem> findAllCartItemsByCart(Card card) {
        List<CardItem> resultList = entityManager.createQuery("from CardItem c WHERE c.card =: card").setParameter("card", card).getResultList();
        entityManager.close();
        return resultList;
    }

    @Override
    public void deleteCartItemById(long cardItemId) {
        entityManager.createNativeQuery("DELETE FROM cartItem WHERE cartItemId = :cardItemId ")
                .setParameter("cardItemId",cardItemId).executeUpdate();
        entityManager.close();
    }
}
