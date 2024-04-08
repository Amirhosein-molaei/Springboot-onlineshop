package com.molaei.data;

import com.molaei.data.entities.Card;
import com.molaei.data.entities.CardItem;
import com.molaei.data.entities.Product;

import java.util.List;

public interface CardItemDAO {

    List<CardItem> findUserByProduct(Product product);

    void save(CardItem cartItem);

    void removeByCart(Card cart);

    List<CardItem> findAllCartItemsByCart(Card cart);

    //	@Modifying
//	@Transactional
//	@Query(value="DELETE  FROM cartItem  WHERE cartItemId = :cartItemId ",nativeQuery=true)
    void deleteCartItemById(long cartItemId);
}
