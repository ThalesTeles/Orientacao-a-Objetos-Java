package modulo7_testes.exercicios;

import java.time.LocalDate;

/** Fixação 7 (Guia 19), versão DIFÍCIL de testar: o "hoje" vem direto do relógio do computador. */
public class VencimentoAcoplado {

    public boolean vencido(LocalDate data) {
        return data.isBefore(LocalDate.now());
    }
}
