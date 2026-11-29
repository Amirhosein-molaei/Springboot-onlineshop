package com.molaei.service;

import com.molaei.data.entities.Card;
import com.molaei.data.entities.CustomerOrder;

import java.util.List;

public interface CustomerOrderService {

    public void addCustomerOrder(CustomerOrder customerOrder);

    double getCustomerOrderGrandTotal(long cartId);

    CustomerOrder getCustomerOrderByCard(Card cart);

    List<CustomerOrder> getAllCustomerOrder();


    public CustomerOrder getCustomerOrderById(long customerOrderId);

    public void deleteCustomerOrderById(long customerOrderId);
}
