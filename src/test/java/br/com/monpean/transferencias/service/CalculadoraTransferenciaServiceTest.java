package br.com.monpean.transferencias.service;

import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import java.time.LocalDate;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class CalculadoraTransferenciaServiceTest {

    @Test
    void deveCalcularTaxaParaTransferenciaNoMesmoDia() {
        // Arrange - preparação
        var calculadora = new CalculadoraTransferenciaService();
        var valor = new BigDecimal("1000.00");
        var dataAgendamento = LocalDate.of(2026, 12, 19);
        var dataTransferencia = dataAgendamento;

        // Act - execução
        var taxa = calculadora.calcularTaxa(
                valor, dataAgendamento, dataTransferencia
        );

        // Assert - validação
        assertThat(taxa).isEqualByComparingTo(new BigDecimal("28.00"));
    }

    @Test
    void deveCalcularTaxaParaTransferenciaEntreUmeDezDias() {
        // Arrange - preparação
        var calculadora = new CalculadoraTransferenciaService();
        var valor = new BigDecimal("1000.00");
        var dataAgendamento = LocalDate.of(2026, 12, 19);
        var dataTransferencia = dataAgendamento.plusDays(10);

        // Act - execução
        var taxa = calculadora.calcularTaxa(
                valor, dataAgendamento, dataTransferencia
        );

        // Assert - validação
        assertThat(taxa).isEqualByComparingTo((new BigDecimal("12.00")));
    }

    @Test
    void deveCalcularTaxaParaTransferenciaEntreOnzeEVinteDias() {
        // Arrange - preparação
        var calculadora = new CalculadoraTransferenciaService();
        var valor = new BigDecimal("1000.00");
        var dataAgendamento = LocalDate.of(2026, 12, 19);
        var dataTransferencia = dataAgendamento.plusDays(15);

        // Act - execução
        var taxa = calculadora.calcularTaxa(
                valor, dataAgendamento, dataTransferencia
        );

        // Assert - validação
        assertThat(taxa).isEqualByComparingTo(new BigDecimal("82.00"));
    }

    @Test
    void deveCalcularTaxaParaTransferenciaEntreVinteEUmETrintaDias() {
        // Arrange - preparação
        var calculadora = new CalculadoraTransferenciaService();
        var valor = new BigDecimal("1000.00");
        var dataAgendamento = LocalDate.of(2026, 12, 19);
        var dataTransferencia = dataAgendamento.plusDays(25);

        // Act - execução
        var taxa = calculadora.calcularTaxa(
                valor, dataAgendamento, dataTransferencia
        );

        // Assert - validação
        assertThat(taxa).isEqualByComparingTo(new BigDecimal("69.00"));
    }

    @Test
    void deveCalcularTaxaParaTransferenciaEntreTrintaEUmEQuarentaDias() {
        // Arrange - preparação
        var calculadora = new CalculadoraTransferenciaService();
        var valor = new BigDecimal("1000.00");
        var dataAgendamento = LocalDate.of(2026, 12, 19);
        var dataTransferencia = dataAgendamento.plusDays(35);

        // Act - execução
        var taxa = calculadora.calcularTaxa(
                valor, dataAgendamento, dataTransferencia
        );

        // Assert - validação
        assertThat(taxa).isEqualByComparingTo(new BigDecimal("47.00"));
    }

    @Test
    void deveCalcularTaxaParaTransferenciaEntreQuarentaEUmECinquentaDias() {
        // Arrange - preparação
        var calculadora = new CalculadoraTransferenciaService();
        var valor = new BigDecimal("1000.00");
        var dataAgendamento = LocalDate.of(2026, 12, 19);
        var dataTransferencia = dataAgendamento.plusDays(45);

        // Act - execução
        var taxa = calculadora.calcularTaxa(
                valor, dataAgendamento, dataTransferencia
        );

        // Assert - validação
        assertThat(taxa).isEqualByComparingTo(new BigDecimal("17.0"));
    }

    @Test
    void deveLancarExcecaoParaTransferenciaComPeriodoNaoAplicavel() {
        // Arrange - preparação
        var calculadora = new CalculadoraTransferenciaService();
        var valor = new BigDecimal("1000.00");
        var dataAgendamento = LocalDate.of(2026, 12, 19);
        var dataTransferencia = dataAgendamento.plusDays(55);

        //Assert exception
        assertThatThrownBy(() -> calculadora.calcularTaxa(valor, dataAgendamento, dataTransferencia))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Não é possível agendar transferências com mais de 50 dias de antecedência.");
    }

    @Test
    void deveLancarExcecaoParaTransferenciaComPeriodoNegativo() {
        // Arrange - preparação
        var calculadora = new CalculadoraTransferenciaService();
        var valor = new BigDecimal("1000.00");
        var dataAgendamento = LocalDate.of(2026, 12, 19);
        var dataTransferencia = dataAgendamento.minusDays(5);

        //Assert exception
        assertThatThrownBy(() -> calculadora.calcularTaxa(valor, dataAgendamento, dataTransferencia))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("A data de transferência não pode ser anterior à data de agendamento.");
    }
}