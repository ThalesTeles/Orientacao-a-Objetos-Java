package modulo6_dados_excecoes_io.excecoes.exercicios;

/** Fixação 5 (Guia 17): funções com domínio restrito. A exceção é o modo de dizer "x não pertence ao domínio". */
public class Matematica {

    private Matematica() {
    }

    /** @throws IllegalArgumentException se n &lt; 0 (n! só é definido para n em N) */
    public static int fatorial(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("fatorial indefinido para n negativo: " + n);
        }
        int resultado = 1;
        for (int k = 2; k <= n; k++) {
            resultado = Math.multiplyExact(resultado, k);        // ArithmeticException: integer overflow
        }
        return resultado;
    }

    /** @throws IllegalArgumentException se x &lt; 0 (a raiz real não existe) */
    public static double raiz(double x) {
        if (x < 0) {
            throw new IllegalArgumentException("raiz real indefinida para x negativo: " + x);
        }
        return Math.sqrt(x);
    }
}
