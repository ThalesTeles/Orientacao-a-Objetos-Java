package modulo3_relacionamentos.aninhadas.erros;

// ERRO INTENCIONAL (Guia 8): classe aninhada static lendo campo de instância da externa.
public class ErroStaticAcessaInstancia {

    private final String nome = "Germinação";

    public static class Faixa {
        public String descrever() {
            return "Faixa de " + nome;
        }
    }
}
