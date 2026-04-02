package com.exampleGreenEnergy.GreenEnergy.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Data
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class Consumo {

    @NotNull
    private Integer id;
    @NotNull
    private Integer id_cliente;
    @NotNull
    private Integer kWhConsumidos;

    @NotBlank(message = "no")
    private String mes;
}
