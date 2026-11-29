package com.molaei.controllers;

import com.molaei.data.entities.Authorities;
import com.molaei.data.entities.Card;
import com.molaei.data.entities.Customer;
import com.molaei.data.entities.Users;
import com.molaei.exeptions.CustomError;
import com.molaei.service.AuthoritiesService;
import com.molaei.service.CardService;
import com.molaei.service.CustomerService;
import com.molaei.service.UsersService;
import com.molaei.validators.PasswordValidator;
import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.WebDataBinder;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.validation.Valid;
import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/customer")
@AllArgsConstructor
@Data
public class CustomerRegisterController {

    private CustomerService customerService;
    private UsersService usersService;
    private AuthoritiesService authoritiesService;
    private CardService cardService;
    private PasswordValidator passwordValidator;

    @GetMapping("/register")
    public String registerCustomer(@ModelAttribute("customer") Customer customer){
        return "registerCustomer";
    }

    @PostMapping("/register")
    public String save(@Valid @ModelAttribute("customer") Customer customer , BindingResult result, Model model, HttpServletRequest request){

        if(result.hasErrors()){
            return "registerCustomer";
        }

        List<Customer> customers = customerService.getAllCustomers();

        if (customers == null)
            customers = new ArrayList<>();

        for (Customer customer1 : customers){
            if (customer1.getCustomerEmail().equals(customer.getCustomerEmail())){
                model.addAttribute("emailMsg", "this email has been used before");
                return "registerCustomer";
            }
            if (customer1.getUsername().equals(customer.getUsername())){
                model.addAttribute("usernameMsg", "this username already exists");
                return "registerCustomer";
            }
        }

        customer.setEnabled(true);
        customerService.addCustomer(customer);

        Users user = new Users();
        user.setCustomerId(customer.getCustomerId());
        user.setEnabled(true);
        user.setUsername(customer.getUsername());
        user.setPassword(customer.getPassword());

        usersService.addUsers(user);

        Authorities authorities = new Authorities();
        authorities.setAuthorityType("ROLE_USER");
        authorities.setUsername(customer.getUsername());
        authoritiesService.addAuthorities(authorities);

        Card card = new Card();
        card.setGrandTotal(0);
        card.setCustomer(customer);

        cardService.addCard(card);

        customer.setCard(card);
        customerService.updateCustomer(customer);

        autoLogin(customer, request);
        return "registerCustomerSuccess";


    }

    private void autoLogin(Customer customer, HttpServletRequest request){
        String username = customer.getUsername();
        String password = customer.getPassword();

        request.getSession();

        Authentication authentication = new UsernamePasswordAuthenticationToken(username, password);
        SecurityContextHolder.getContext().setAuthentication(authentication);
    }

    @RequestMapping("/customer/update")
    public String customerUpdate(){

        return "updateCustomer";
    }


    @RequestMapping(value="/customer/update",method=RequestMethod.POST)
    public String customerUpdatePost(@RequestParam("username")String username, @RequestParam("password")String password, Model model){

        Customer customer=customerService.findCustomerByUsernameAndPassword(username, password);

        if (customer==null) {
            return "updateCustomer";
        }

        model.addAttribute("customer",customer);
        model.addAttribute("update","update");

        return "registerCustomer";
    }

    public ModelAndView resolveException(HttpServletRequest request, HttpServletResponse response, Object handler, Exception ex) {

        ModelAndView modelAndView=new ModelAndView();
        CustomError error=new CustomError();

        error.setMessage("Your request is not valid.Please Enter a valid request.");
        modelAndView.addObject("customError", error);
        modelAndView.setViewName("error_page");

        return modelAndView;
    }

    @InitBinder
    public void initBinder(WebDataBinder binder){
        binder.addValidators(passwordValidator);
    }
}
