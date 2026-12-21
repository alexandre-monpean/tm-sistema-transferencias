package br.com.monpean.transferencias.service;

import br.com.monpean.transferencias.exception.DataTransferenciaInvalidaException;
import br.com.monpean.transferencias.exception.TaxaNaoAplicavelException;
import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import java.time.LocalDate;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class CalculadoraTransferenciaServiceTest {
    private final CalculadoraTransferenciaService calculadora = new CalculadoraTransferenciaService();
    private final BigDecimal valor = new BigDecimal("1000.00");
    private final LocalDate dataAgendamento = LocalDate.of(2026, 12, 19);

    @Test
    void deveCalcularTaxaParaTransferenciaNoMesmoDia() {
        var taxa = calculadora.calcularTaxa(valor, dataAgendamento, dataAgendamento);

        assertThat(taxa).isEqualByComparingTo(new BigDecimal("28.00"));
    }

    @Test
    void deveArredondarTaxaParaDuasCasasDecimais() {
        var taxa = calculadora.calcularTaxa(new BigDecimal("123.45"), dataAgendamento, dataAgendamento);

        assertThat(taxa).isEqualTo(new BigDecimal("6.09"));
    }

    @Test
    void deveArredondarMeioCentavoParaCima() {
        var taxa = calculadora.calcularTaxa(new BigDecimal("123.40"), dataAgendamento, dataAgendamento);

        assertThat(taxa).isEqualTo(new BigDecimal("6.09"));
    }

    @Test
    void deveCalcularTaxaParaTransferenciaEntreUmeDezDias() {
        var dataTransferencia = dataAgendamento.plusDays(10);
        var taxa = calculadora.calcularTaxa(valor, dataAgendamento, dataTransferencia);

        assertThat(taxa).isEqualTo(new BigDecimal("12.00"));
    }

    @Test
    void deveCalcularTaxaParaTransferenciaEntreOnzeEVinteDias() {
        var dataTransferencia = dataAgendamento.plusDays(15);
        var taxa = calculadora.calcularTaxa(valor, dataAgendamento, dataTransferencia);

        assertThat(taxa).isEqualByComparingTo(new BigDecimal("82.00"));
    }

    @Test
    void deveCalcularTaxaParaTransferenciaEntreVinteEUmETrintaDias() {
        var dataTransferencia = dataAgendamento.plusDays(25);
        var taxa = calculadora.calcularTaxa(valor, dataAgendamento, dataTransferencia);

        assertThat(taxa).isEqualByComparingTo(new BigDecimal("69.00"));
    }

    @Test
    void deveCalcularTaxaParaTransferenciaEntreTrintaEUmEQuarentaDias() {
        var dataTransferencia = dataAgendamento.plusDays(35);
        var taxa = calculadora.calcularTaxa(valor, dataAgendamento, dataTransferencia);

        assertThat(taxa).isEqualByComparingTo(new BigDecimal("47.00"));
    }

    @Test
    void deveCalcularTaxaParaTransferenciaEntreQuarentaEUmECinquentaDias() {
        var dataTransferencia = dataAgendamento.plusDays(45);
        var taxa = calculadora.calcularTaxa(
                valor, dataAgendamento, dataTransferencia
        );

        assertThat(taxa).isEqualByComparingTo(new BigDecimal("17.0"));
    }

    @Test
    void deveLancarExcecaoParaTransferenciaComPeriodoNaoAplicavel() {
        var dataTransferencia = dataAgendamento.plusDays(55);

        assertThatThrownBy(() -> calculadora.calcularTaxa(valor, dataAgendamento, dataTransferencia))
                .isInstanceOf(TaxaNaoAplicavelException.class);
    }

    @Test
    void deveLancarExcecaoParaTransferenciaComPeriodoNegativo() {
        var dataTransferencia = dataAgendamento.minusDays(5);

        assertThatThrownBy(() -> calculadora.calcularTaxa(valor, dataAgendamento, dataTransferencia))
                .isInstanceOf(DataTransferenciaInvalidaException.class);
    }
}
