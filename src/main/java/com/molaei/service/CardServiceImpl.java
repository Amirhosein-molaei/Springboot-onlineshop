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

    @Autowired
    CustomerOrderService customerOrderService;

    @Transactional
    @Override
    public void addCard(Card card) {
        cardDAO.save(card);
    }

    @Transactional(readOnly = true)
    @Override
    public Card getCardById(long cardId) {
        return cardDAO.findById(cardId).orElseThrow(() -> new RuntimeException());
    }


    @Transactional(readOnly = true)
    @Override
    public Card getCardByCustomerId(long customerId) {
        return cardDAO.findCardByCustomer_CustomerId(customerId);
    }



    @Transactional(readOnly = true)
    @Override
    public Card validateCustomer(long cardId) throws IOException {
        Card card = getCardById(cardId);

        if (card == null || card.getCardItems().size() == 0){
            throw new IOException(card+"");
        }

        updateCard(card);
        return getCardById(cardId);
    }



    private Card updateCard(Card card) {
        double grandTotal = 0;

        grandTotal = customerOrderService.getCustomerOrderGrandTotal(card.getCartId());

        card.setGrandTotal(grandTotal);
        cardDAO.save(card);

        return card;
    }

}
