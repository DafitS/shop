package com.market.shop.validator.impl;


import com.market.shop.model.dto.user.UserCreateDto;
import com.market.shop.validator.PasswordStrong;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

import java.util.regex.Pattern;


public class PasswordStrongCheck implements ConstraintValidator<PasswordStrong, UserCreateDto> {

    @Override
    public boolean isValid(UserCreateDto value, ConstraintValidatorContext context) {

        String regex = "^(?=.*[A-Z])(?=.*[a-z])(?=.*\\d)(?=.*[!@#$%^&*]).{8,}$";

        return Pattern.matches(regex, value.password());
    }
}
