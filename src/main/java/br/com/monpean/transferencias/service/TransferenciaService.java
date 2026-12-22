package br.com.monpean.transferencias.service;

import br.com.monpean.transferencias.dto.TransferenciaRequest;
import br.com.monpean.transferencias.dto.TransferenciaResponse;
import br.com.monpean.transferencias.entity.Transferencia;
import br.com.monpean.transferencias.repository.TransferenciaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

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

    public List<TransferenciaResponse> consultarExtrato() {
        return transferenciaRepository.findAll().stream()
                .map(TransferenciaResponse::new)
                .collect(Collectors.toList());
    }
}
