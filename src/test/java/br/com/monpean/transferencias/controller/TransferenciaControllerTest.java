package br.com.monpean.transferencias.controller;

import br.com.monpean.transferencias.service.TransferenciaService;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.web.bind.MethodArgumentNotValidException;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(TransferenciaController.class)
class TransferenciaControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockBean
    private TransferenciaService transferenciaService;

    private ObjectNode agendamentoValido() {
        return objectMapper.createObjectNode()
                .put("contaOrigem", "0000001234")
                .put("contaDestino", "0000005678")
                .put("valor", 100)
                .put("dataTransferencia", LocalDate.now().toString());
    }

    @Test
    void deveAceitarAgendamentoComDadosValidos() throws Exception {
        mockMvc.perform(post("/api/transferencias")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(agendamentoValido().toString()))
                .andExpect(status().isCreated());
    }

    @Test
    void deveRejeitarAgendamentoSemDataTransferencia() throws Exception {
        ObjectNode pedido = agendamentoValido();
        pedido.remove("dataTransferencia");

        Exception erro = mockMvc.perform(post("/api/transferencias")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(pedido.toString()))
                .andExpect(status().isBadRequest())
                .andReturn().getResolvedException();

        MethodArgumentNotValidException validacao =
                assertInstanceOf(MethodArgumentNotValidException.class, erro);
        assertTrue(validacao.getBindingResult().hasFieldErrors("dataTransferencia"));
    }

}
