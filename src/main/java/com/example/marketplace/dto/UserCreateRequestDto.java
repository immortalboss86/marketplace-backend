package com.example.marketplace.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public class UserCreateRequestDto {
    @NotBlank(message = "Email must not be blank")
    @Email(message = "Email must be valid")
    private String email;
    @NotBlank(message = "Name must not be blank")
    private String name;

    public UserCreateRequestDto() {
    }


    public String getEmail() {
        return email;
    }

    public String getName() {
        return name;
    }
}
