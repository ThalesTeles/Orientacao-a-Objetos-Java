package modulo3_relacionamentos.visibilidade;

// Um membro de cada nível de acesso, para testar quem enxerga o quê.
public class Niveis {

    public String publico = "público";
    protected String protegido = "protegido";
    String pacote = "de pacote";
    private String privado = "privado";

    public String lerPrivado() {
        return privado;
    }
}
