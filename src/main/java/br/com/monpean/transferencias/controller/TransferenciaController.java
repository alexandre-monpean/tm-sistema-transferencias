package br.com.monpean.transferencias.controller;

import br.com.monpean.transferencias.dto.TransferenciaRequest;
import br.com.monpean.transferencias.dto.TransferenciaResponse;
import br.com.monpean.transferencias.service.TransferenciaService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api")
public class TransferenciaController {

    private final TransferenciaService transferenciaService;

    @PostMapping("/agendar")
    public ResponseEntity<TransferenciaResponse> agendarTransferencia(
            @RequestBody @Valid TransferenciaRequest transferenciaRequest) {
        var transferencia = transferenciaService.agendarTransferencia(transferenciaRequest);
        return ResponseEntity.ok(transferencia);
    }

    @GetMapping("/extrato")
    public ResponseEntity<List<TransferenciaResponse>> consultarExtrato() {
        var listaTransferencias = transferenciaService.consultarExtrato();
        return ResponseEntity.ok(listaTransferencias);
    }
}
