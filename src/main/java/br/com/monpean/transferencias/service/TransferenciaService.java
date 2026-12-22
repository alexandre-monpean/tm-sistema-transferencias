package br.com.monpean.transferencias.service;

import br.com.monpean.transferencias.Transferencia;
import br.com.monpean.transferencias.dto.TransferenciaRequest;
import br.com.monpean.transferencias.repository.TransferenciaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TransferenciaService {
    private final CalculadoraTransferenciaService calculadoraTransferenciaService;
    private final TransferenciaRepository transferenciaRepository;

    @Transactional
    public Transferencia agendarTransferencia(TransferenciaRequest transferenciaRequest) {
        BigDecimal taxa = calculadoraTransferenciaService.calcularTaxa(
                transferenciaRequest.getValor(),
                LocalDate.now(),
                transferenciaRequest.getDataTransferencia());

        Transferencia transferencia = Transferencia.builder()
                .contaOrigem(transferenciaRequest.getContaOrigem())
                .contaDestino(transferenciaRequest.getContaDestino())
                .valor(transferenciaRequest.getValor())
                .taxa(taxa)
                .dataAgendamento(LocalDate.now())
                .dataTransferencia(transferenciaRequest.getDataTransferencia())
                .build();

        return transferenciaRepository.save(transferencia);
    }

    public List<Transferencia> consultarExtrato() {
        return transferenciaRepository.findAll();
    }
}
