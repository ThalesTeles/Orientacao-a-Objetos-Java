package modulo4_heranca_polimorfismo.estatico.inicializacao;

/** A classe só é inicializada quando algo exige (JLS 12.4.1). Constante não exige (Guia 11, Etapa 6). */
public class Carregada {

    public static final int CONSTANTE = 7;
    public static int variavel = 8;

    static {
        System.out.println("Carregada: inicializada");
    }

    public static void metodo() {
        System.out.println("Carregada.metodo()");
    }
}
