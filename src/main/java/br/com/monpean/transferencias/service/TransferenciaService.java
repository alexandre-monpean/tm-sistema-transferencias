package br.com.monpean.transferencias.service;

import br.com.monpean.transferencias.dto.TransferenciaRequest;
import br.com.monpean.transferencias.dto.TransferenciaResponse;
import br.com.monpean.transferencias.entity.Transferencia;
import br.com.monpean.transferencias.repository.TransferenciaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;

@Service
@RequiredArgsConstructor
public class TransferenciaService {
    private final CalculadoraTransferenciaService calculadoraTransferenciaService;
    private final TransferenciaRepository transferenciaRepository;

    @Transactional
    public TransferenciaResponse agendarTransferencia(TransferenciaRequest transferenciaRequest) {
        LocalDate dataAgendamento = LocalDate.now();

        BigDecimal taxa = calculadoraTransferenciaService.calcularTaxa(
                transferenciaRequest.getValor(),
                dataAgendamento,
                transferenciaRequest.getDataTransferencia());

        Transferencia transferencia = Transferencia.builder()
                .contaOrigem(transferenciaRequest.getContaOrigem())
                .contaDestino(transferenciaRequest.getContaDestino())
                .valor(transferenciaRequest.getValor())
                .taxa(taxa)
                .dataAgendamento(dataAgendamento)
                .dataTransferencia(transferenciaRequest.getDataTransferencia())
                .build();

        Transferencia salva = transferenciaRepository.save(transferencia);
        return new TransferenciaResponse(salva);
    }

    public Page<TransferenciaResponse> consultarExtrato(Pageable paginacao) {
        return transferenciaRepository.findAll(paginacao).map(TransferenciaResponse::new);
    }
}
