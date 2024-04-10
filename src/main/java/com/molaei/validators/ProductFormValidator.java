package com.molaei.validators;

import com.molaei.data.entities.Product;
import org.springframework.validation.Errors;
import org.springframework.validation.Validator;

public class ProductFormValidator implements Validator {
    @Override
    public boolean supports(Class<?> clazz) {
        return Product.class.equals(clazz);
    }

    @Override
    public void validate(Object target, Errors errors) {

        Product product=(Product) target;

        if (product.getProductCategory().equalsIgnoreCase("NONE")) {
            errors.rejectValue("productCategory", "empty", "Please select  a product category");
        }
		/*
		ValidationUtils.rejectIfEmptyOrWhitespace(errors,"productPrice","empty","ProductPrice can not be empty");

		ValidationUtils.rejectIfEmptyOrWhitespace(errors,"unitInStock", "empty","UnitInStock can not be empty");



		ValidationUtils.rejectIfEmptyOrWhitespace(errors,"discount","empty", "Discount can not be empty");*/
    }
}
