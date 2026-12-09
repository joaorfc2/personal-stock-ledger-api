package org.example.personalstockledgerapi.factory;

import org.example.personalstockledgerapi.dto.OperacaoRequest;
import org.example.personalstockledgerapi.entity.Operacao;
import org.springframework.stereotype.Component;

@Component
public class OperacaoFactory {

    public Operacao criar(OperacaoRequest request) {
        return new Operacao(
                request.nomeAtivo().trim(),
                request.quantidade(),
                request.totalMontante(),
                request.dataTransacao(),
                request.tipoTransacao()
        );
    }
}
