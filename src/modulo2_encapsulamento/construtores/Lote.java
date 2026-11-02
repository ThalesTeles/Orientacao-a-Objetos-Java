package modulo2_encapsulamento.construtores;

// Mostra a ordem de inicialização: valores padrão, inicializadores e blocos (na ordem do texto), corpo do construtor.
public class Lote {

    private String codigo = anunciar("inicializador de codigo");
    private int mudas = 5;
    private String origem = anunciar("inicializador de origem");

    {
        anunciar("bloco de inicializacao");
    }

    public Lote(String codigo, int mudas) {
        anunciar("corpo de Lote(String, int)");
        this.codigo = codigo;
        this.mudas = mudas;
    }

    public Lote(String codigo) {
        this(codigo, 10);
        anunciar("corpo de Lote(String)");
    }

    public Lote() {
        this("sem codigo");
        anunciar("corpo de Lote()");
    }

    private String anunciar(String etapa) {
        System.out.println("  " + etapa + " (mudas = " + mudas + ")");
        return etapa;
    }

    public String descrever() {
        return codigo + ": " + mudas + " mudas, origem " + origem;
    }
}
