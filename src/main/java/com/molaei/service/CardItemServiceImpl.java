package com.molaei.service;

import com.molaei.data.CardItemDAO;
import com.molaei.data.entities.Card;
import com.molaei.data.entities.CardItem;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class CardItemServiceImpl implements CardItemService{

    @Autowired
    ProductService productService;

    @Autowired
    CardItemDAO cardItemDAO;

    @Transactional
    @Override
    public void addCardItem(CardItem cardItem) {
        cardItemDAO.save(cardItem);
    }

    @Transactional
    @Override
    public void deleteCardItem(CardItem cardItem) {
        cardItemDAO.deleteCartItemById(cardItem.getCartItemId());
    }

    @Transactional
    @Override
    public void removeAllCardItems(Card card) {
        List<CardItem> cardItems = card.getCardItems();

        for (CardItem item : cardItems){
            deleteCardItem(item);
        }
    }

    @Transactional(readOnly = true)
    @Override
    public CardItem getCardItemByProduct(long productId) {

        List<CardItem> cartItems=cardItemDAO.findUserByProduct(productService.find(productId));
        return cartItems.get(0);
    }

    @Transactional(readOnly = true)
    @Override
    public List<CardItem> findAllCardItemsByCard(Card card) {
        return cardItemDAO.findAllCartItemsByCart(card);
    }
}
