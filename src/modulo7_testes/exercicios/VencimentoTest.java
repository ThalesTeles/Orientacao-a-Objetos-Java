package modulo7_testes.exercicios;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.Clock;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import org.junit.jupiter.api.Test;

/** Fixação 7 (Guia 19): com um relógio parado, o resultado não depende do dia em que o teste roda. */
class VencimentoTest {

    private static final ZoneId FUSO = ZoneId.of("America/Fortaleza");
    private final Vencimento vencimento = new Vencimento(
        Clock.fixed(Instant.parse("2026-12-02T15:00:00Z"), FUSO));          // quarta, 02/12/2026

    @Test
    void ontemEstaVencido() {
        assertTrue(vencimento.vencido(LocalDate.of(2026, 12, 1)));
    }

    @Test
    void hojeAindaNaoVenceu() {
        assertFalse(vencimento.vencido(LocalDate.of(2026, 12, 2)));
    }

    @Test
    void contaOsDiasQueFaltam() {
        assertEquals(29, vencimento.diasAteVencer(LocalDate.of(2026, 12, 31)));
        assertEquals(-1, vencimento.diasAteVencer(LocalDate.of(2026, 12, 1)));
    }
}
