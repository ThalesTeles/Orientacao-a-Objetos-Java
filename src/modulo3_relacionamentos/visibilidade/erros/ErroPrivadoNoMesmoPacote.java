package modulo3_relacionamentos.visibilidade;

// ERRO INTENCIONAL (Guia 7): private não vale nem para o mesmo pacote.
// (Este arquivo declara o pacote visibilidade, mas fica em erros/ para não entrar na compilação.)
public class ErroPrivadoNoMesmoPacote {

    public String ler(Niveis n) {
        return n.privado;
    }
}
