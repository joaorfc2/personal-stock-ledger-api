package org.example.personalstockledgerapi.repository;

import org.example.personalstockledgerapi.entity.Operacao;
import org.example.personalstockledgerapi.entity.TipoTransacao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public interface OperacaoRepository extends JpaRepository<Operacao, Long> {

    List<Operacao> findByDataTransacaoBetweenOrderByDataTransacaoAscIdAsc(
            LocalDate dataInicio, LocalDate dataFim);

    List<Operacao> findByDataTransacaoBetweenAndTipoTransacaoOrderByDataTransacaoAscIdAsc(
            LocalDate dataInicio, LocalDate dataFim, TipoTransacao tipoTransacao);

    @Query("""
            select coalesce(sum(o.totalMontante), 0)
            from Operacao o
            where o.dataTransacao between :dataInicio and :dataFim
              and o.tipoTransacao = :tipoTransacao
            """)
    BigDecimal somarMontantePorPeriodoETipo(
            @Param("dataInicio") LocalDate dataInicio,
            @Param("dataFim") LocalDate dataFim,
            @Param("tipoTransacao") TipoTransacao tipoTransacao);
}
