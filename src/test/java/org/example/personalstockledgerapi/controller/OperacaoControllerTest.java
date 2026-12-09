package org.example.personalstockledgerapi.controller;

import org.example.personalstockledgerapi.repository.OperacaoRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.hamcrest.Matchers.hasSize;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
class OperacaoControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private OperacaoRepository operacaoRepository;

    @BeforeEach
    void limparOperacoes() {
        operacaoRepository.deleteAll();
    }

    @Test
    void registraConsultaEResumeOperacoesPorPeriodo() throws Exception {
        registrar("{\"nomeAtivo\":\"PETR4\",\"quantidade\":10,\"totalMontante\":350.50,"
                + "\"dataTransacao\":\"2025-03-10\",\"tipoTransacao\":\"COMPRA\"}");
        registrar("{\"nomeAtivo\":\"PETR4\",\"quantidade\":4,\"totalMontante\":160.00,"
                + "\"dataTransacao\":\"2025-03-11\",\"tipoTransacao\":\"VENDA\"}");

        mockMvc.perform(get("/v1/operacoes")
                        .param("dataInicio", "2025-03-10")
                        .param("dataFim", "2025-03-11")
                        .param("tipoTransacao", "COMPRA"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(1)))
                .andExpect(jsonPath("$[0].nomeAtivo").value("PETR4"))
                .andExpect(jsonPath("$[0].totalMontante").value(350.50));

        mockMvc.perform(get("/v1/operacoes/resumo")
                        .param("dataInicio", "2025-03-10")
                        .param("dataFim", "2025-03-11"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.totalCompras").value(350.50))
                .andExpect(jsonPath("$.totalVendas").value(160.00));
    }

    @Test
    void rejeitaOperacaoComDadosInvalidos() throws Exception {
        mockMvc.perform(post("/v1/operacoes")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"nomeAtivo\":\" \",\"quantidade\":0,\"totalMontante\":0,"
                                + "\"dataTransacao\":\"2025-03-10\",\"tipoTransacao\":\"INVALIDA\"}"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.status").value(400));
    }

    @Test
    void rejeitaPeriodoInvertido() throws Exception {
        mockMvc.perform(get("/v1/operacoes")
                        .param("dataInicio", "2025-03-12")
                        .param("dataFim", "2025-03-11"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.message").value(
                        "dataInicio deve ser anterior ou igual a dataFim"));
    }

    @Test
    void disponibilizaDocumentacaoOpenApi() throws Exception {
        mockMvc.perform(get("/v3/api-docs"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.info.title").value("Personal Stock Ledger API"))
                .andExpect(jsonPath("$.paths['/v1/operacoes'].post").exists())
                .andExpect(jsonPath("$.paths['/v1/operacoes/resumo'].get").exists())
                .andExpect(jsonPath("$.tags[0].name").value("Operacoes"))
                .andExpect(jsonPath("$.tags[0].description").value(
                        "Gerencie as operações de ativos, registre a compra e venda de ativos para controlar suas operações"));
    }

    private void registrar(String corpo) throws Exception {
        mockMvc.perform(post("/v1/operacoes")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(corpo))
                .andExpect(status().isCreated());
    }
}
