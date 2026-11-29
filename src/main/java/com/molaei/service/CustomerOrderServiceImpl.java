package com.molaei.service;

import com.molaei.data.CustomerOrderDao;
import com.molaei.data.entities.Card;
import com.molaei.data.entities.CardItem;
import com.molaei.data.entities.CustomerOrder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class CustomerOrderServiceImpl implements CustomerOrderService{

    @Autowired
    private CustomerOrderDao customerOrderDao;

    @Autowired
    private CardService cartService;

    @Transactional
    @Override
    public void addCustomerOrder(CustomerOrder customerOrder) {

        Card card =customerOrder.getCard();

        CustomerOrder oldCustomerOrder=customerOrderDao.getCustomerOrderByCard(card);
        if (oldCustomerOrder!=null) {

            oldCustomerOrder.setCustomer(card.getCustomer());
            oldCustomerOrder.setShippingAddress(card.getCustomer().getShippingAddress());
            oldCustomerOrder.setBillingAddress(card.getCustomer().getBillingAddress());
            customerOrderDao.save(oldCustomerOrder);

        }

        else {
            customerOrder.setCustomer(card.getCustomer());
            customerOrder.setShippingAddress(card.getCustomer().getShippingAddress());
            customerOrder.setBillingAddress(card.getCustomer().getBillingAddress());

            customerOrderDao.save(customerOrder);
        }
    }

    @Transactional(readOnly = true)
    @Override
    public double getCustomerOrderGrandTotal(long cardId) {

        double grandTotal=0;
        Card card =cartService.getCardById(cardId);


        List<CardItem> cartItems= card.getCardItems();

        for (CardItem cardItem : cartItems) {
            grandTotal += cardItem.getTotalPrice();
        }


        return grandTotal;
    }

    @Transactional(readOnly = true)
    @Override
    public CustomerOrder getCustomerOrderByCard(Card card) {
        return customerOrderDao.getCustomerOrderByCard(card);
    }

    @Transactional(readOnly = true)
    @Override
    public List<CustomerOrder> getAllCustomerOrder() {
        return (List<CustomerOrder>) customerOrderDao.findAll();
    }

    @Transactional(readOnly = true)
    @Override
    public CustomerOrder getCustomerOrderById(long customerOrderId) {
        return customerOrderDao.findById(customerOrderId).get();
    }

    @Transactional
    @Override
    public void deleteCustomerOrderById(long customerOrderId) {
        customerOrderDao.deleteById(customerOrderId);
    }
}
