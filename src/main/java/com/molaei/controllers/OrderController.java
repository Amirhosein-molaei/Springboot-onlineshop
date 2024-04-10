package com.molaei.controllers;

import com.molaei.data.entities.Card;
import com.molaei.data.entities.Customer;
import com.molaei.data.entities.CustomerOrder;
import com.molaei.exeptions.CustomError;
import com.molaei.service.CardService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.HandlerExceptionResolver;
import org.springframework.web.servlet.ModelAndView;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@Controller
public class OrderController implements HandlerExceptionResolver {

    @Autowired
    private CardService cardService;

    @RequestMapping("/order/{cardId}")
    public String createOrder(@PathVariable("cardId")long cardId){

        CustomerOrder customerOrder=new CustomerOrder();

        Card card = cardService.getCardById(cardId);
        customerOrder.setCard(card);

        Customer customer= card.getCustomer();
        customerOrder.setCustomer(customer);
        customerOrder.setBillingAddress(customer.getBillingAddress());
        customerOrder.setShippingAddress(customer.getShippingAddress());

        //customerOrderService.addCustomerOrder(customerOrder);
        return "redirect:/checkout?cardId="+cardId;
    }

    public ModelAndView resolveException(HttpServletRequest request, HttpServletResponse response, Object handler, Exception ex) {
        ModelAndView modelAndView=new ModelAndView();
        CustomError error=new CustomError();

        error.setMessage("Your request is not valid.Please Enter a valid request.");
        modelAndView.addObject("customError", error);
        modelAndView.setViewName("error_page");

        return modelAndView;
    }
}
