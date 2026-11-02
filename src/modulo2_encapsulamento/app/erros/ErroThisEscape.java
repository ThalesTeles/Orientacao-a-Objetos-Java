// AVISO INTENCIONAL (Guia 6): compila, mas o javac -Xlint:all avisa [this-escape]: o construtor chama um método
// public que uma subclasse poderia sobrescrever, e esse método rodaria antes de o objeto estar completo.
public class ErroThisEscape {

    private String nome = "sem nome";

    public ErroThisEscape(String nome) {
        setNome(nome);
    }

    public void setNome(String nome) {
        if (nome != null) {
            this.nome = nome;
        }
    }

    public String getNome() {
        return nome;
    }
}
