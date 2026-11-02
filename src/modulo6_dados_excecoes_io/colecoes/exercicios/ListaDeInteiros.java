package modulo6_dados_excecoes_io.colecoes.exercicios;

import java.util.Arrays;

/**
 * Uma lista de inteiros "feita à mão" sobre um array que cresce.
 * É, em miniatura, o que o ArrayList faz por dentro.
 */
public class ListaDeInteiros {

    private int[] dados = new int[2];
    private int tamanho;
    private int copias;                       // quantas cópias de elemento o objeto já fez

    public void add(int valor) {
        if (tamanho == dados.length) {
            copias += tamanho;
            dados = Arrays.copyOf(dados, dados.length * 2);
        }
        dados[tamanho] = valor;
        tamanho++;
    }

    public int get(int indice) {
        if (indice < 0 || indice >= tamanho) {
            throw new IndexOutOfBoundsException("Índice " + indice + ", tamanho " + tamanho);
        }
        return dados[indice];
    }

    public int remove(int indice) {
        int removido = get(indice);
        for (int i = indice; i < tamanho - 1; i++) {
            dados[i] = dados[i + 1];          // desloca para a esquerda
            copias++;
        }
        tamanho--;
        return removido;
    }

    /** Fixação 7: insere no meio, deslocando para a direita os elementos de indice em diante. */
    public void inserir(int indice, int valor) {
        if (indice < 0 || indice > tamanho) {
            throw new IndexOutOfBoundsException("Índice " + indice + ", tamanho " + tamanho);
        }
        if (tamanho == dados.length) {
            copias += tamanho;
            dados = Arrays.copyOf(dados, dados.length * 2);
        }
        for (int i = tamanho; i > indice; i--) {
            dados[i] = dados[i - 1];
            copias++;
        }
        dados[indice] = valor;
        tamanho++;
    }

    public int size() {
        return tamanho;
    }

    public int capacidade() {
        return dados.length;
    }

    public int getCopias() {
        return copias;
    }
}
