package br.com.monpean.transferencias.service;

import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

@Service
public class CalculadoraTransferenciaService {
    public BigDecimal calcularTaxa(BigDecimal valor, LocalDate dataAgendamento, LocalDate dataTransferencia) {
        long diasEntre = ChronoUnit.DAYS.between(dataAgendamento, dataTransferencia);

        //fail fast
        if (diasEntre < 0) {
            throw new IllegalArgumentException("A data de transferência não pode ser anterior à data de agendamento.");
        }

        if (diasEntre > 55) {
            throw new IllegalArgumentException("Data de transferência não pode ser superior a 55 dias da data de agendamento");
        }

        if (diasEntre == 0) {
            return valor.multiply(new BigDecimal("0.025")).add(new BigDecimal("3"));
        } else if (diasEntre <= 10) {
            return new BigDecimal("12");
        } else if (diasEntre <= 20) {
            return valor.multiply(new BigDecimal("0.082"));
        } else if (diasEntre <= 30) {
            return valor.multiply(new BigDecimal("0.069"));
        } else if (diasEntre <= 40) {
            return valor.multiply(new BigDecimal("0.047"));
        } else if (diasEntre <= 50) {
            return valor.multiply(new BigDecimal("0.017"));
        }

        return BigDecimal.ZERO;
    }
}
