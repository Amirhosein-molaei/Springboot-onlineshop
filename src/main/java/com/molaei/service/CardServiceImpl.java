package com.molaei.service;

import com.molaei.data.CardDAO;
import com.molaei.data.entities.Card;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.io.IOException;

@Service
public class CardServiceImpl implements CardService{

    @Autowired
    CardDAO cardDAO;

    @Transactional
    @Override
    public void addCard(Card card) {
        cardDAO.save(card);
    }

    @Transactional(readOnly = true)
    @Override
    public Card getCardById(long cardId) {
        return cardDAO.find(cardId);
    }

    @Transactional(readOnly = true)
    @Override
    public Card validateCustomer(long cartId) throws IOException {
        return null;
    }

}
