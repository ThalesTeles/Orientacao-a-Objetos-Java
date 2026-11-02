package modulo5_abstracao.abstrata.medicao;

/**
 * Guia 12, etapa 4. O construtor de uma classe abstrata roda quando uma filha concreta é criada.
 * ARMADILHA DIDÁTICA: ele chama um método abstrato, e a filha ainda não terminou de se construir.
 */
public abstract class Medidor {

    private final String codigo;

    // O aviso [this-escape] do javac aponta exatamente a armadilha ensinada aqui; mantemos de propósito.
    @SuppressWarnings("this-escape")
    protected Medidor(String codigo) {
        this.codigo = codigo;
        System.out.println("Medidor(" + codigo + "): antes de descrever()");
        System.out.println("  -> " + descrever());
        System.out.println("Medidor(" + codigo + "): depois de descrever()");
    }

    public abstract String descrever();

    public String getCodigo() {
        return codigo;
    }
}
