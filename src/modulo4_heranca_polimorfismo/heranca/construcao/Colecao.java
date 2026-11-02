package modulo4_heranca_polimorfismo.heranca.construcao;

/** Composição na construção: um objeto-parte também é construído, no momento da inicialização do campo. */
public class Colecao extends Organismo {

    private final Planta destaque = new Planta("Destaque", 12.0f);

    public Colecao(String nome) {
        super(nome);
        rastro("  Colecao: fim do construtor");
    }
}
