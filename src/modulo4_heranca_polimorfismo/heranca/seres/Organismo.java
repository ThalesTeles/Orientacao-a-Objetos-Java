package modulo4_heranca_polimorfismo.heranca.seres;

/**
 * Raiz da hierarquia biológica do guia 9. Não declara "extends": o Java
 * acrescenta sozinho "extends Object".
 */
public class Organismo {

    private final String nome;

    public Organismo(String nome) {
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }
}
