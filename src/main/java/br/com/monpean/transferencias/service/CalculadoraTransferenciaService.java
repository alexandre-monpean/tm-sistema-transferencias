package br.com.monpean.transferencias.service;

import br.com.monpean.transferencias.exception.DataTransferenciaInvalidaException;
import br.com.monpean.transferencias.exception.TaxaNaoAplicavelException;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

@Service
public class CalculadoraTransferenciaService {
    public BigDecimal calcularTaxa(BigDecimal valor, LocalDate dataAgendamento, LocalDate dataTransferencia) {
        long diasEntre = ChronoUnit.DAYS.between(dataAgendamento, dataTransferencia);

        //fail fast
        if (diasEntre < 0) {
            throw new DataTransferenciaInvalidaException("A data de transferência não pode ser anterior à data de agendamento.");
        }

        if (diasEntre > 50) {
            throw new TaxaNaoAplicavelException("Não é possível agendar transferências com mais de 50 dias de antecedência.");
        }

        BigDecimal taxa;
        if (diasEntre == 0) {
            taxa = valor.multiply(new BigDecimal("0.025")).add(new BigDecimal("3"));
        } else if (diasEntre <= 10) {
            taxa = new BigDecimal("12");
        } else if (diasEntre <= 20) {
            taxa = valor.multiply(new BigDecimal("0.082"));
        } else if (diasEntre <= 30) {
            taxa = valor.multiply(new BigDecimal("0.069"));
        } else if (diasEntre <= 40) {
            taxa = valor.multiply(new BigDecimal("0.047"));
        } else {
            taxa = valor.multiply(new BigDecimal("0.017"));
        }

        return taxa.setScale(2, RoundingMode.HALF_UP);
    }
}
