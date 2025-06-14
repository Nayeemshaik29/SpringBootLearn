package com.codingshuttle.springbootwebmvc.homework.homeworkapp.validation;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.*;

@Documented
@Constraint(validatedBy = StrongPasswordValidator.class)
@Target({ElementType.FIELD})
@Retention(RetentionPolicy.RUNTIME)
public @interface StrongPassword {
    String message() default "Password must be strong (1 uppercase, 1 lowercase, 1 special char, min 10 chars)";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}