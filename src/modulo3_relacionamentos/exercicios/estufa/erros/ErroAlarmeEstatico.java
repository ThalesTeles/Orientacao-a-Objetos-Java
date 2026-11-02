package modulo3_relacionamentos.exercicios.estufa.erros;

// ERRO INTENCIONAL (Guia 8, exercício resolvido 3): Alarme marcado como static, mas lê o limite da estufa.
public class ErroAlarmeEstatico {

    private final double limite = 30.0;

    private static class Alarme {
        boolean dispara(double valor) {
            return valor > limite;
        }
    }
}
