package com.codingshuttle.springbootwebtutorial.springbootwebtutorial.dto;


import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class EmployeeDTO {

    private Long id;
    //@NotEmpty(message = "Require field in Employee: name")
    //@NotBlank
    //@NotNull
    @Size(min = 3,max = 12,message = "Number of Characters in name should be in the range: [3,21]")
    private String name;
    @Email(message = "Email Should be a valid Email")
    private String email;
    @Max(value = 80,message = "Age cannot be greater then 80")
    @Min(value = 18,message = "Age cannot be lessthan 18")
    private Integer age;


    @NotNull(message = "We have to pass the Roles")
    @Pattern(regexp = "^(ADMIN|USER)$",message = "Role should be ADMIN OR USER")
    private String role;// ADMIN, USER
    @NotNull(message = "Salary of Employee Should be NotNull") @Positive(message = "Salary of Employee Should be Positive")

    @Digits(integer = 6,fraction = 2)
    private Double salary;
    @PastOrPresent(message = "dateOfJoining field of employee cannot be in future")
    private LocalDate dateOfJoining;

    @AssertTrue(message = "Employee should be active")
    @JsonProperty("isActive")
    private boolean isActive;


}