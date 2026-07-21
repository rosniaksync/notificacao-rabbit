package com.ms.user_microsservice.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record UserDto(

        @NotBlank
        String nome,

        @NotBlank
        @Email
        String email
) {
}
