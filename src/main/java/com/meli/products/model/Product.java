package com.meli.products.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Product {
    private int id;

    @NotBlank(message = "O Campo ´Nome´ é Obrigatório")
    private String name;

    @NotBlank(message = "O Campo ´Descrição´ é Obrigatório")
    private String description;

    @NotNull(message = "O Campo ´Preço´ é Obrigatório")
    @Positive(message = "O Campo ´Preço´ deve ser positivo")
    private double price;
}
