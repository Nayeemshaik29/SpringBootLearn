package com.codingshuttle.springbootwebmvc.homework.homeworkapp.entity;


import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.*;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Entity
public class Department {

        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;

        @NotBlank
        @Size(min = 2, max = 30)
        private String title;

        @NotNull
        private Boolean isActive;

        @PastOrPresent
        private LocalDateTime createdAt;

        @Email
        private String email;

        @Pattern(regexp = "^[A-Za-z0-9 ]+$")
        private String code;

        @Min(1)
        @Max(100)
        private int rank;

        @AssertTrue
        private boolean verified;

        //@PrimeNumber
        private Integer primeCode;
}
