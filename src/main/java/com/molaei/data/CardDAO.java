package com.molaei.data;

import com.molaei.data.entities.Card;

import java.util.List;

public interface CardDAO {

    Card findUserByCardId(long cardId);

    void save(Card card);

    List<Card> findAll();

    void delete(long id);

    Card find(long id);
}
