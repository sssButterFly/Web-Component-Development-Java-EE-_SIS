package org.example.sis;

import jakarta.validation.constraints.*;

public class UserRequest {

    @NotBlank
    @Pattern(regexp = "^[A-Za-z]+$")
    public String name;

    @NotBlank
    @Email
    public String email;

    @Min(18)
    public int age;
}