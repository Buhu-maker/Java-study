package com.example.demo;

import jakarta.validation.constraints.*;

public record NovaKniha(
        @NotBlank(message = "Název nesmí být prázdný")
        @Size(max = 100, message = "max 100 znaků pls")
        String nazev,

        @NotBlank(message = "Autor nesmí být prázdný")
        String autor,

        @Min(value = 1450, message = "minimální rok je 1450")
        @Max(value = 2100, message = "max rok je 2100")
        @NotNull(message = "rok musí být vyplněný")
        Integer rok
) {}
