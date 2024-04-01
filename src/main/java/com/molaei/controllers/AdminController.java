package com.molaei.controllers;

import com.molaei.data.entities.Product;
import com.molaei.service.ProductService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import java.util.List;

@Controller
@RequestMapping("/admin")
@AllArgsConstructor
public class AdminController {

    ProductService service;

    @RequestMapping
    public String adminPage(){
        return "admin";
    }

    @RequestMapping("/productManagement/{pageNumber}")
    public ModelAndView productManagement(@PathVariable Integer pageNumber, ModelAndView modelAndView){
        List<Product> products = service.findAll();
        modelAndView.addObject("products", products);
        modelAndView.setViewName("productInventory");
        return modelAndView;
    }

    @RequestMapping("/productManagement/search/{pageNumber}")
    public ModelAndView ProductManagement(@PathVariable("pageNumber") Integer pageNumber, ModelAndView modelAndView, @RequestParam("searchTerm") String searchTerm){
        List<Product> products = service.getAllProductsByBrandOrModelOrCategory(searchTerm);
        modelAndView.addObject("products", products);
        modelAndView.setViewName("productInventory");
        return modelAndView;
    }
}
