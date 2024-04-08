package com.molaei.service;

import com.molaei.data.entities.Card;

import java.io.IOException;

public interface CardService {

    public void addCard(Card card);

    public Card getCardById(long cardId);

    Card validateCustomer(long cardId) throws IOException;
}
