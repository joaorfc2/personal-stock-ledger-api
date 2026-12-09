package org.example.personalstockledgerapi.service;

import org.example.personalstockledgerapi.dto.OperacaoRequest;
import org.example.personalstockledgerapi.dto.OperacaoResponse;
import org.example.personalstockledgerapi.dto.ResumoOperacoesResponse;
import org.example.personalstockledgerapi.entity.Operacao;
import org.example.personalstockledgerapi.entity.TipoTransacao;
import org.example.personalstockledgerapi.factory.OperacaoFactory;
import org.example.personalstockledgerapi.repository.OperacaoRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Service
@Transactional
public class OperacaoService {

    private final OperacaoRepository operacaoRepository;
    private final OperacaoFactory operacaoFactory;

    public OperacaoService(OperacaoRepository operacaoRepository, OperacaoFactory operacaoFactory) {
        this.operacaoRepository = operacaoRepository;
        this.operacaoFactory = operacaoFactory;
    }

    public OperacaoResponse registrar(OperacaoRequest request) {
        Operacao operacao = operacaoFactory.criar(request);
        return OperacaoResponse.from(operacaoRepository.save(operacao));
    }

    @Transactional(readOnly = true)
    public List<OperacaoResponse> consultar(LocalDate dataInicio, LocalDate dataFim,
                                             TipoTransacao tipoTransacao) {
        validarPeriodo(dataInicio, dataFim);
        List<Operacao> operacoes = tipoTransacao == null
                ? operacaoRepository.findByDataTransacaoBetweenOrderByDataTransacaoAscIdAsc(dataInicio, dataFim)
                : operacaoRepository.findByDataTransacaoBetweenAndTipoTransacaoOrderByDataTransacaoAscIdAsc(
                        dataInicio, dataFim, tipoTransacao);
        return operacoes.stream().map(OperacaoResponse::from).toList();
    }

    @Transactional(readOnly = true)
    public ResumoOperacoesResponse resumir(LocalDate dataInicio, LocalDate dataFim,
                                            TipoTransacao tipoTransacao) {
        validarPeriodo(dataInicio, dataFim);
        BigDecimal totalCompras = tipoTransacao == TipoTransacao.VENDA
                ? BigDecimal.ZERO
                : operacaoRepository.somarMontantePorPeriodoETipo(dataInicio, dataFim, TipoTransacao.COMPRA);
        BigDecimal totalVendas = tipoTransacao == TipoTransacao.COMPRA
                ? BigDecimal.ZERO
                : operacaoRepository.somarMontantePorPeriodoETipo(dataInicio, dataFim, TipoTransacao.VENDA);
        return new ResumoOperacoesResponse(dataInicio, dataFim, tipoTransacao, totalCompras, totalVendas);
    }

    private void validarPeriodo(LocalDate dataInicio, LocalDate dataFim) {
        if (dataInicio.isAfter(dataFim)) {
            throw new IllegalArgumentException("dataInicio deve ser anterior ou igual a dataFim");
        }
    }
}
