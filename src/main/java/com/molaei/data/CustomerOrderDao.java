package com.molaei.data;

import com.molaei.data.entities.Card;
import com.molaei.data.entities.CustomerOrder;

import java.util.List;

public interface CustomerOrderDao {

    CustomerOrder getCustomerOrderByCard(Card cart);

    void save(CustomerOrder product);

    List<CustomerOrder> findAll();

    void delete(long id);

    CustomerOrder find(long id);
}
