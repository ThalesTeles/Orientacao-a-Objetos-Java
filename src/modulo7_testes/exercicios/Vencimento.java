package modulo7_testes.exercicios;

import java.time.Clock;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

/**
 * Fixação 7 (Guia 19): o relógio entra como DEPENDÊNCIA (Clock). Em produção usa-se o relógio do sistema;
 * no teste, um Clock.fixed. Quem precisa de um serviço externo (hora, sorteio, arquivo) recebe-o de fora.
 */
public class Vencimento {

    private final Clock relogio;

    public Vencimento(Clock relogio) {
        this.relogio = relogio;
    }

    public Vencimento() {
        this(Clock.systemDefaultZone());
    }

    public boolean vencido(LocalDate data) {
        return data.isBefore(LocalDate.now(relogio));
    }

    /** Dias que faltam para a data (negativo se já passou). */
    public long diasAteVencer(LocalDate data) {
        return ChronoUnit.DAYS.between(LocalDate.now(relogio), data);
    }
}
