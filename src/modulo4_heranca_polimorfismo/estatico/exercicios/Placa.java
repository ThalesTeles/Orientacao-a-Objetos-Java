package modulo4_heranca_polimorfismo.estatico.exercicios;

/** Fixação 1 e 2 (Guia 11): contador de classe e contador de instância na mesma classe. */
public class Placa {

    private static int emitidas = 0;

    private int copias = 0;
    private final int numero;

    public Placa() {
        emitidas++;
        copias++;
        numero = emitidas * 10 + copias;
    }

    public void duplicar() {
        copias++;
        emitidas++;
    }

    public String info() {
        return numero + "/" + copias + "/" + emitidas;
    }

    public static int totalEmitidas() {
        return emitidas;
    }
}
