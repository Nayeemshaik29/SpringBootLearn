package com.codingshuttle.springbootwebmvc.homework.homeworkapp.validation;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.*;

@Documented
@Constraint(validatedBy = PrimeNumberValidator.class)
@Target({ElementType.FIELD})
@Retention(RetentionPolicy.RUNTIME)
public @interface PrimeNumber {
    String message() default "Number is not a prime";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}
