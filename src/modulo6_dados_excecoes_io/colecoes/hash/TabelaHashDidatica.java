package modulo6_dados_excecoes_io.colecoes.hash;

import java.util.ArrayList;
import java.util.List;

/**
 * Conjunto de Strings com tabela de hash em miniatura (baldes com listas, sem redimensionar),
 * só para mostrar o mecanismo: hashCode -> índice do balde -> equals dentro do balde.
 * O HashSet do JDK faz o mesmo, com muito mais cuidado.
 */
public class TabelaHashDidatica {

    private final List<List<String>> baldes = new ArrayList<>();
    private int comparacoes;

    public TabelaHashDidatica(int numeroDeBaldes) {
        for (int i = 0; i < numeroDeBaldes; i++) {
            baldes.add(new ArrayList<>());
        }
    }

    /** Índice do balde: o hashCode (que pode ser negativo) reduzido ao intervalo [0, baldes). */
    public int indice(String chave) {
        return Math.floorMod(chave.hashCode(), baldes.size());
    }

    public boolean adicionar(String chave) {
        List<String> balde = baldes.get(indice(chave));
        for (String existente : balde) {
            comparacoes++;
            if (existente.equals(chave)) {
                return false;
            }
        }
        balde.add(chave);
        return true;
    }

    public boolean contem(String chave) {
        for (String existente : baldes.get(indice(chave))) {
            comparacoes++;
            if (existente.equals(chave)) {
                return true;
            }
        }
        return false;
    }

    public int getComparacoes() {
        return comparacoes;
    }

    public void zerarComparacoes() {
        comparacoes = 0;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < baldes.size(); i++) {
            sb.append('[').append(i).append("] ").append(baldes.get(i)).append('\n');
        }
        return sb.toString().stripTrailing();
    }
}
