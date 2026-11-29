package com.molaei.controllers;

import com.molaei.data.entities.Card;
import com.molaei.data.entities.CardItem;
import com.molaei.data.entities.Customer;
import com.molaei.data.entities.Product;
import com.molaei.exeptions.CustomError;
import com.molaei.service.CardItemService;
import com.molaei.service.CardService;
import com.molaei.service.CustomerService;
import com.molaei.service.ProductService;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.User;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.HandlerExceptionResolver;
import org.springframework.web.servlet.ModelAndView;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.util.List;

@RestController
@RequestMapping("/rest/card")
public class CardItemController {

    @Autowired
    CardService cardService;

    @Autowired
    private CustomerService customerService;

    @Autowired
    ProductService productService;

    @Autowired
    CardItemService cardItemService;

    //GET CART FOR REST SERVICE
    @ApiOperation(value = "find card by id", response = Card.class, produces = MediaType.APPLICATION_JSON_VALUE)
    @GetMapping("/{cardId}")
    public Card getCardById(@PathVariable("cardId")int cardId){

        return cardService.getCardById(cardId);
    }


    //REMOVE CART/CLEAR CART

    @DeleteMapping(value="/{cardId}")
    @ResponseStatus(value= HttpStatus.OK)
    public void clearCard(@PathVariable(value="cardId")int cardId){

        Card card = cardService.getCardById(cardId);
        cardItemService.removeAllCardItems(card);
        cardService.getCardById(cardId);
    }



    //ADD PRODUCT IN THE CART
    @RequestMapping(value="/add/{productId}",method= RequestMethod.PUT)
    @ResponseStatus(value= HttpStatus.NO_CONTENT)
    public void addItem(@PathVariable("productId")int productId, @AuthenticationPrincipal User activeUser){

        Customer customer=customerService.findCustomerByUsername(activeUser.getUsername());
//		Cart cart=customer.getCart();
        Card card = cardService.getCardById(customer.getCustomerId());
        Product product=productService.getProductById(productId);


        List<CardItem> cardItems= card.getCardItems();




        //IF PRODUCT ALREDAY EXIST IN CART THEN INCRESE ITS QUANTITY

        for(int i=0;i<cardItems.size();i++){

            if (product.getProductId()==cardItems.get(i).getProduct().getProductId()) {
//		if (product.getProductId()==cartItems.get(i).getProductId()) {
                CardItem cardItem =cardItems.get(i);
                cardItem.setQuantity(cardItem.getQuantity()+1);
                cardItem.setTotalPrice(product.getProductPrice()* cardItem.getQuantity());
                cardItemService.addCardItem(cardItem);

                return;
            }
        }


        //IF PRODUCT IS NEW


        CardItem cardItem =new CardItem();
        cardItem.setProduct(product);
        cardItem.setQuantity(1);
        cardItem.setTotalPrice(product.getProductPrice()* cardItem.getQuantity());
        cardItem.setCard(card);
        cardItemService.addCardItem(cardItem);


    }

    //REMOVE A CARDITEM FROM CART

    @RequestMapping(value="/remove/{productId}",method= RequestMethod.PUT)
    @ResponseStatus(value= HttpStatus.OK)
    public void removeItem(@PathVariable("productId") int productId){
        System.out.println("--------------hahah----------------");
        CardItem cardItem= cardItemService.getCardItemByProduct(productId);

        System.out.println("C:"+cardItem.getTotalPrice());
        System.out.println(cardItem);
        cardItemService.deleteCardItem(cardItem);
        System.out.println("c:hpoihpoifihihitih-----------");
    }


    //EXCEPTION HANDLING

    @ExceptionHandler(IllegalArgumentException.class)
    @ResponseStatus(value= HttpStatus.INTERNAL_SERVER_ERROR,reason="")
    public void handleClientErrors(Exception e){}


    @ExceptionHandler(Exception.class)
    @ResponseStatus(value= HttpStatus.BAD_REQUEST,reason="Illegal request,please verify your payload")
    public void handleServerErrors(Exception e){}

    @ExceptionHandler(RuntimeException.class)
    @ResponseStatus(value= HttpStatus.NOT_FOUND,reason="not found")
    public void handleServerNotFoundErrors(RuntimeException e){}

}
