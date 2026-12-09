package org.example.personalstockledgerapi.dto;

import org.example.personalstockledgerapi.entity.TipoTransacao;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;
import java.time.LocalDate;

public record OperacaoRequest(
        @NotBlank String nomeAtivo,
        @NotNull @Positive Integer quantidade,
        @NotNull @DecimalMin("0.01") BigDecimal totalMontante,
        @NotNull LocalDate dataTransacao,
        @NotNull TipoTransacao tipoTransacao
) {
}
