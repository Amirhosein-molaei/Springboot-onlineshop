package com.molaei.data;

import com.molaei.data.entities.Card;
import com.molaei.data.entities.CustomerOrder;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CustomerOrderDao extends JpaRepository<CustomerOrder, Long> {

    CustomerOrder getCustomerOrderByCard(Card cart);
}
