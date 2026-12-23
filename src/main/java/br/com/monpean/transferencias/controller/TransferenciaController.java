package br.com.monpean.transferencias.controller;

import br.com.monpean.transferencias.dto.TransferenciaRequest;
import br.com.monpean.transferencias.dto.TransferenciaResponse;
import br.com.monpean.transferencias.service.TransferenciaService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/transferencias")
public class TransferenciaController {

    private final TransferenciaService transferenciaService;

    @PostMapping
    public ResponseEntity<TransferenciaResponse> agendarTransferencia(
            @RequestBody @Valid TransferenciaRequest transferenciaRequest) {
        var transferencia = transferenciaService.agendarTransferencia(transferenciaRequest);
        return ResponseEntity.status(HttpStatus.CREATED).body(transferencia);
    }

    @GetMapping
    public ResponseEntity<Page<TransferenciaResponse>> consultarExtrato(
            @PageableDefault(size = 10, sort = {"dataAgendamento", "id"}, direction = Sort.Direction.DESC)
            Pageable paginacao) {
        return ResponseEntity.ok(transferenciaService.consultarExtrato(paginacao));
    }
}
