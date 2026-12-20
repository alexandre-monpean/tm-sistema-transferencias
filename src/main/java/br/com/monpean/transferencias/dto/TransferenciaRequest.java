package br.com.monpean.transferencias.dto;

import lombok.Getter;
import lombok.Setter;

import javax.validation.constraints.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@Getter
@Setter
public class TransferenciaRequest {

    @NotBlank(message = "A conta de origem é obrigatória.")
    @Pattern(
            regexp = "^[0-9]{10}$",
            message = "A conta de origem deve conter 10 dígitos."
    )
    private String contaOrigem;

    @NotBlank(message = "A conta de destino é obrigatória.")
    @Pattern(
            regexp = "^[0-9]{10}$",
            message = "A conta de destino deve conter 10 dígitos."
    )
    private String contaDestino;

    @NotNull(message = "O valor é obrigatório.")
    @Positive(message = "O valor deve ser maior que zero.")
    @Digits(
            integer = 17,
            fraction = 2,
            message = "O valor deve possuir até 17 dígitos inteiros e 2 decimais."
    )
    private BigDecimal valor;

    @NotNull(message = "A data da transferência é obrigatória.")
    private LocalDate dataTransferencia;
}