package modulo4_heranca_polimorfismo.estatico.exercicios;

/** Fixação 4 (Guia 11): o contador avança de PASSO em PASSO. */
public class ContaEmPassos {

    private static final int PASSO = 7;
    private static int proximo = 200;

    private final int numero;

    public ContaEmPassos() {
        numero = proximo;
        proximo += PASSO;
    }

    public int getNumero() {
        return numero;
    }
}
