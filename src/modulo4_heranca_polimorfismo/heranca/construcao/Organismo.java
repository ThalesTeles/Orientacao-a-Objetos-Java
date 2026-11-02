package modulo4_heranca_polimorfismo.heranca.construcao;

/** Versão da hierarquia com rastros (println) para mostrar a ordem de construção. */
public class Organismo {

    private String nome = rastro("  Organismo: inicializador do campo nome", "(sem nome)");

    {
        rastro("  Organismo: bloco de inicialização");
    }

    public Organismo(String nome) {
        rastro("  Organismo: início do construtor");
        this.nome = nome;
        rastro("  Organismo: fim do construtor (nome = " + nome + ")");
    }

    protected static void rastro(String mensagem) {
        System.out.println(mensagem);
    }

    /** Imprime a mensagem e devolve o valor inicial do campo. */
    protected static <T> T rastro(String mensagem, T valorInicial) {
        System.out.println(mensagem);
        return valorInicial;
    }

    public String getNome() {
        return nome;
    }
}
