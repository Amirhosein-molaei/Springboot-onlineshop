package com.molaei.controllers;

import com.molaei.data.entities.Card;
import com.molaei.data.entities.Customer;
import com.molaei.exeptions.CustomError;
import com.molaei.service.CardService;
import com.molaei.service.CustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.User;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.HandlerExceptionResolver;
import org.springframework.web.servlet.ModelAndView;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;


@Controller
@RequestMapping("/customer/card")
public class CardController implements HandlerExceptionResolver {

    @Autowired
    private CustomerService customerService;

    @Autowired
    private CardService cardService;

    @RequestMapping
    public String getCard(@AuthenticationPrincipal User activeUser){
        Customer customer = customerService.findCustomerByUsername(activeUser.getUsername());
//	        long cartId = customer.getCart().getCartId();
        Card card = cardService.getCardByCustomerId(customer.getCustomerId());
        long cardId = card.getCartId();

        return "redirect:/customer/cart/" + cardId;
    }

    @RequestMapping("/{cardId}")
    public String getCardRedirect(@PathVariable(value = "cardId") long cardId, Model model){
        model.addAttribute("cardId", cardId);

        return "card";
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
