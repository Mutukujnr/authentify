package com.digitalvortex.authentication_system.request;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ProfileRequest {

    @NotBlank(message = "firstname is required")
    @Size(min = 2,message = "first name must be atleast two characters")
    private String firstName;

    @NotBlank(message = "lastname is required")
    @Min(value = 2,message = "last name must be atleast two characters")
    private String lastName;

    @Email(message = "please enter a valid email")
    @NotNull(message = "email is required")
    private  String email;

    @NotBlank(message = "password is required")
    @Size(min = 6,message = "password must be atleast six characters")
    private String password;
}
