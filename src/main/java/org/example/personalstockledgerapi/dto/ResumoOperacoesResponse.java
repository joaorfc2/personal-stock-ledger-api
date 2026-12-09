package org.example.personalstockledgerapi.dto;

import org.example.personalstockledgerapi.entity.TipoTransacao;

import java.math.BigDecimal;
import java.time.LocalDate;

public record ResumoOperacoesResponse(
        LocalDate dataInicio,
        LocalDate dataFim,
        TipoTransacao tipoTransacao,
        BigDecimal totalCompras,
        BigDecimal totalVendas
) {
}
