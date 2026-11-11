package com.example.testes.teste_automatizado.domain.Dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

public record UserDto(
     @NotBlank
     @Pattern(regexp = "^[\\p{L} ]+$", message = "O campo deve conter somente letras")
    String nome,

    @NotBlank

    Integer senha,

    @NotBlank
    @Email

    String email
) {


}
