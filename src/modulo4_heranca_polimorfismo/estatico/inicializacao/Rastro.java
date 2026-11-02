package modulo4_heranca_polimorfismo.estatico.inicializacao;

/** Imprime uma mensagem e a devolve, para podermos usá-la como inicializador de campo. */
public final class Rastro {

    private Rastro() {
    }

    public static String dizer(String mensagem) {
        System.out.println(mensagem);
        return mensagem;
    }
}
