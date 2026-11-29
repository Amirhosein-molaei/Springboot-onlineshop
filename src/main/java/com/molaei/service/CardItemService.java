package com.molaei.service;

import com.molaei.data.entities.Card;
import com.molaei.data.entities.CardItem;

import java.util.List;

public interface CardItemService {

    public void addCardItem(CardItem cardItem);

    public void deleteCardItem(CardItem cardItem);


    public void removeAllCardItems(Card card);

    CardItem getCardItemByProduct(long productId);
    List<CardItem> findAllCardItemsByCard(Card card);
}
