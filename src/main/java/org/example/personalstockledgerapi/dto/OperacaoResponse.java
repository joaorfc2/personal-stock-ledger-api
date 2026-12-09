package org.example.personalstockledgerapi.dto;

import org.example.personalstockledgerapi.entity.Operacao;
import org.example.personalstockledgerapi.entity.TipoTransacao;

import java.math.BigDecimal;
import java.time.LocalDate;

public record OperacaoResponse(
        Long id,
        String nomeAtivo,
        Integer quantidade,
        BigDecimal totalMontante,
        LocalDate dataTransacao,
        TipoTransacao tipoTransacao
) {
    public static OperacaoResponse from(Operacao operacao) {
        return new OperacaoResponse(
                operacao.getId(),
                operacao.getNomeAtivo(),
                operacao.getQuantidade(),
                operacao.getTotalMontante(),
                operacao.getDataTransacao(),
                operacao.getTipoTransacao()
        );
    }
}
