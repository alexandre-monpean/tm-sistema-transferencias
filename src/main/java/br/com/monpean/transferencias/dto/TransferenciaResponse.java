package br.com.monpean.transferencias.dto;

import br.com.monpean.transferencias.entity.Transferencia;
import lombok.Getter;

import java.math.BigDecimal;
import java.time.LocalDate;

@Getter
public class TransferenciaResponse {
    private final Long id;
    private final String contaOrigem;
    private final String contaDestino;
    private final BigDecimal valor;
    private final BigDecimal taxa;
    private final LocalDate dataAgendamento;
    private final LocalDate dataTransferencia;

    public TransferenciaResponse(Transferencia transferencia) {
        this.id = transferencia.getId();
        this.contaOrigem = transferencia.getContaOrigem();
        this.contaDestino = transferencia.getContaDestino();
        this.valor = transferencia.getValor();
        this.taxa = transferencia.getTaxa();
        this.dataAgendamento = transferencia.getDataAgendamento();
        this.dataTransferencia = transferencia.getDataTransferencia();
    }
}
