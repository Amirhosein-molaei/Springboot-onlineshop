package com.molaei.data;

import com.molaei.data.entities.Card;
import com.molaei.data.entities.CardItem;
import com.molaei.data.entities.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Repository
public interface CardItemDAO extends JpaRepository<CardItem, Long> {

    //TODO : why user in carditem dao??
    List<CardItem> findUserByProduct(Product product);

    void removeByCard(Card card);

    List<CardItem> findAllByCard(Card cart);

//    @Modifying
//	@Transactional
//	@Query(value="DELETE FROM carditem WHERE cardItemId = :cardItemId ",nativeQuery=true)
    void deleteByCardItemId(long cardItemId);
}
