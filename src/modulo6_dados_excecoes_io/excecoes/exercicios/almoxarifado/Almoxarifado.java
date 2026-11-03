package modulo6_dados_excecoes_io.excecoes.exercicios.almoxarifado;

import java.util.HashMap;
import java.util.Map;

/** Fixação 7 (Guia 17): estoque de materiais de laboratório, com falhas modeladas como exceções verificadas. */
public class Almoxarifado {

    private final Map<String, Integer> itens = new HashMap<>();

    public void guardar(String item, int quantidade) {
        if (quantidade <= 0) {
            throw new IllegalArgumentException("a quantidade deve ser positiva: " + quantidade);
        }
        itens.merge(item, quantidade, Integer::sum);
    }

    public void retirar(String item, int quantidade) throws ItemInexistenteException, QuantidadeInsuficienteException {
        if (quantidade <= 0) {
            throw new IllegalArgumentException("a quantidade deve ser positiva: " + quantidade);
        }
        Integer disponivel = itens.get(item);
        if (disponivel == null) {
            throw new ItemInexistenteException(item);
        }
        if (quantidade > disponivel) {
            throw new QuantidadeInsuficienteException(item, disponivel, quantidade);
        }
        itens.put(item, disponivel - quantidade);
    }

    public int quantidade(String item) {
        return itens.getOrDefault(item, 0);
    }
}
