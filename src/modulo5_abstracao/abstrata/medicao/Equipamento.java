package modulo5_abstracao.abstrata.medicao;

/** Guia 12, etapa 4: a ordem em que campos e construtores executam numa cadeia de classes abstratas. */
public abstract class Equipamento {

    private int serie = anunciar("campo de Equipamento");

    protected Equipamento() {
        System.out.println("construtor de Equipamento (serie=" + serie + ")");
    }

    protected static int anunciar(String texto) {
        System.out.println(texto);
        return 1;
    }
}
