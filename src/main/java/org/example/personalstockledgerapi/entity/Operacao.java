package org.example.personalstockledgerapi.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "operacoes")
public class Operacao {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nomeAtivo;

    @Column(nullable = false)
    private Integer quantidade;

    @Column(nullable = false, precision = 19, scale = 2)
    private BigDecimal totalMontante;

    @Column(nullable = false)
    private LocalDate dataTransacao;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TipoTransacao tipoTransacao;

    protected Operacao() {
    }

    public Operacao(String nomeAtivo, Integer quantidade, BigDecimal totalMontante,
                    LocalDate dataTransacao, TipoTransacao tipoTransacao) {
        this.nomeAtivo = nomeAtivo;
        this.quantidade = quantidade;
        this.totalMontante = totalMontante;
        this.dataTransacao = dataTransacao;
        this.tipoTransacao = tipoTransacao;
    }

    public Long getId() {
        return id;
    }

    public String getNomeAtivo() {
        return nomeAtivo;
    }

    public Integer getQuantidade() {
        return quantidade;
    }

    public BigDecimal getTotalMontante() {
        return totalMontante;
    }

    public LocalDate getDataTransacao() {
        return dataTransacao;
    }

    public TipoTransacao getTipoTransacao() {
        return tipoTransacao;
    }
}
