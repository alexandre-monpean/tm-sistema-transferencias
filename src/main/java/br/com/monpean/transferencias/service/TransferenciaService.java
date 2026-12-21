package br.com.monpean.transferencias.service;

import br.com.monpean.transferencias.Transferencia;
import br.com.monpean.transferencias.dto.TransferenciaRequest;
import br.com.monpean.transferencias.repository.TransferenciaRepository;
import com.fasterxml.jackson.databind.ObjectMapper;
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
    private final ObjectMapper objectMapper;

    @Transactional
    public Transferencia agendarTransferencia(TransferenciaRequest transferenciaRequest) {
        BigDecimal taxa = calculadoraTransferenciaService.calcularTaxa(
                transferenciaRequest.getValor(),
                LocalDate.now(),
                transferenciaRequest.getDataTransferencia());

    Transferencia transferencia = objectMapper.convertValue(transferenciaRequest, Transferencia.class);
        transferencia.setTaxa(taxa);
        transferencia.setDataAgendamento(LocalDate.now());

        transferencia = transferenciaRepository.save(transferencia);

        return transferencia;

    }

    public List<Transferencia> consultarExtrato() {
        return transferenciaRepository.findAll();
    }
}
