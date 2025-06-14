package com.codingshuttle.springbootwebmvc.homework.homeworkapp.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.*;
import lombok.Data;
import org.hibernate.validator.constraints.CreditCardNumber;
import org.hibernate.validator.constraints.URL;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@Entity
public class Employee {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    private String name;

    @Positive
    private int age;

    @Future
    private LocalDate joiningDate;

    @CreditCardNumber
    private String creditCard;

    @URL
    private String profileUrl;

    @Pattern(regexp = "^[a-zA-Z]+$")
    private String position;

    @Digits(integer = 5, fraction = 2)
    private BigDecimal salary;

    @DecimalMin("1000.00")
    private BigDecimal minimumWage;

    //@StrongPassword
    private String password;
}
