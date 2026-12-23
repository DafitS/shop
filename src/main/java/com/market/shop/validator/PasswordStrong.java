package com.market.shop.validator;

import com.market.shop.validator.impl.PasswordStrongCheck;
import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.*;

@Documented
@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
@Constraint(validatedBy = PasswordStrongCheck.class)
public @interface PasswordStrong {

    String message() default"Password is to weak";
    Class<?>[] groups() default{};
    Class<? extends Payload>[] payload()default{};
}
