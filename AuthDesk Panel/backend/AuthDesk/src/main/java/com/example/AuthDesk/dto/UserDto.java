package com.example.AuthDesk.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;


@Getter
@Setter
public class UserDto {

    @NotBlank(message = "Username is required")
    @Size(min = 3, max = 30, message = "Username should be between 3-30 characters")
    private String username;

    @NotBlank(message = "First name is required")
    @Size(min = 3, max = 30, message = "First name should be between 3-30 characters")
    private String firstName;

    @NotBlank(message = "Last name is required")
    @Size(min = 3, max = 30, message = "Last name should be between 3-30 characters")
    private String lastName;

    @NotBlank(message = "Email is required")
    @Email(message = "Email should be proper")
    private String email;

    @NotBlank(message = "Password is required")
    @Pattern(
        regexp = "^.*(?=.{8,})(?=.*[0-9])(?=.*[a-z])(?=.*[A-Z])(?=.*[@#$%^&+=]).*$",
        message = "Password should contain one uppercase, lowercase, special character and number, min 8 digits"
    )
    private String password;
}

