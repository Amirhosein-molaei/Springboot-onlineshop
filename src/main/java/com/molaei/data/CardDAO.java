package com.molaei.data;

import com.molaei.data.entities.Card;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CardDAO extends JpaRepository<Card, Long> {

    Card findCardByCustomer_CustomerId(long cardId);
}
