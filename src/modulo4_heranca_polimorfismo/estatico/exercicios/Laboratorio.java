package modulo4_heranca_polimorfismo.estatico.exercicios;

/** Resolvido 3 (Guia 11): o que é de classe, o que é de objeto, o que é constante. */
public class Laboratorio {

    public static final int CAPACIDADE_MAXIMA = 12;

    private static int proximoCodigo = 1;
    private static int existentes;

    private final String codigo;
    private final String nome;
    private final int anoDeFundacao;
    private int pesquisadores;

    public Laboratorio(String nome, int anoDeFundacao) {
        this.codigo = String.format("LAB-%02d", proximoCodigo);
        proximoCodigo++;
        existentes++;
        this.nome = nome;
        this.anoDeFundacao = anoDeFundacao;
    }

    public boolean admitir() {
        if (pesquisadores >= CAPACIDADE_MAXIMA) {
            return false;
        }
        pesquisadores++;
        return true;
    }

    public static int getExistentes() {
        return existentes;
    }

    public String getCodigo() {
        return codigo;
    }

    public int getPesquisadores() {
        return pesquisadores;
    }

    @Override
    public String toString() {
        return codigo + " " + nome + " (desde " + anoDeFundacao + ", pesquisadores=" + pesquisadores + ")";
    }
}
