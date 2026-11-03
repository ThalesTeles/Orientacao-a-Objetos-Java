package modulo6_dados_excecoes_io.excecoes.recursos;

/**
 * Recurso didático que conta a sua própria vida (abrindo, usando, fechando).
 * Implementa AutoCloseable: pode ser declarado no cabeçalho de um try-with-resources.
 */
public class Recurso implements AutoCloseable {

    private final String nome;
    private final boolean falhaAoFechar;

    public Recurso(String nome) {
        this(nome, false);
    }

    public Recurso(String nome, boolean falhaAoFechar) {
        this.nome = nome;
        this.falhaAoFechar = falhaAoFechar;
        System.out.println("abrindo " + nome);
    }

    public void usar(boolean falhar) {
        System.out.println("usando " + nome);
        if (falhar) {
            throw new IllegalStateException("falha ao usar " + nome);
        }
    }

    /** close() pode ser declarado sem throws: a implementação pode lançar menos do que o contrato permite. */
    @Override
    public void close() {
        System.out.println("fechando " + nome);
        if (falhaAoFechar) {
            throw new IllegalStateException("falha ao fechar " + nome);
        }
    }
}
