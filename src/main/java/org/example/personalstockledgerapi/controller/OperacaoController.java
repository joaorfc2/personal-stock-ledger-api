package org.example.personalstockledgerapi.controller;

import org.example.personalstockledgerapi.dto.OperacaoRequest;
import org.example.personalstockledgerapi.dto.OperacaoResponse;
import org.example.personalstockledgerapi.dto.ResumoOperacoesResponse;
import org.example.personalstockledgerapi.entity.TipoTransacao;
import org.example.personalstockledgerapi.service.OperacaoService;

import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/v1/operacoes")
@Tag(
        name = "Operacoes",
        description = "Gerencie as operações de ativos, registre a compra e venda de ativos para controlar suas operações"
)
public class OperacaoController {

    private final OperacaoService operacaoService;

    public OperacaoController(OperacaoService operacaoService) {
        this.operacaoService = operacaoService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public OperacaoResponse registrar(@Valid @RequestBody OperacaoRequest request) {
        return operacaoService.registrar(request);
    }

    @GetMapping
    public List<OperacaoResponse> consultar(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate dataInicio,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate dataFim,
            @RequestParam(required = false) TipoTransacao tipoTransacao) {
        return operacaoService.consultar(dataInicio, dataFim, tipoTransacao);
    }

    @GetMapping("/resumo")
    public ResumoOperacoesResponse resumir(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate dataInicio,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate dataFim,
            @RequestParam(required = false) TipoTransacao tipoTransacao) {
        return operacaoService.resumir(dataInicio, dataFim, tipoTransacao);
    }
}
