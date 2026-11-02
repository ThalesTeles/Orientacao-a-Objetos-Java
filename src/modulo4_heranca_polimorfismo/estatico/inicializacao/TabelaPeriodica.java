package modulo4_heranca_polimorfismo.estatico.inicializacao;

import java.util.HashMap;
import java.util.Map;

/**
 * Uso legítimo do bloco static: preencher uma tabela de consulta antes do primeiro uso (Guia 11, Etapa 6).
 * MASSAS é static final "em branco": recebe valor uma única vez, no bloco.
 */
public final class TabelaPeriodica {

    private static final Map<String, Double> MASSAS;

    static {
        Map<String, Double> tabela = new HashMap<>();
        tabela.put("H", 1.008);
        tabela.put("C", 12.011);
        tabela.put("N", 14.007);
        tabela.put("O", 15.999);
        tabela.put("Na", 22.990);
        tabela.put("Cl", 35.45);
        MASSAS = Map.copyOf(tabela);
    }

    private TabelaPeriodica() {
    }

    public static double massaMolar(String simbolo) {
        Double massa = MASSAS.get(simbolo);
        if (massa == null) {
            throw new IllegalArgumentException("elemento desconhecido: " + simbolo);
        }
        return massa;
    }

    /** Massa molar de uma substância dada pela contagem de cada elemento. */
    public static double massaMolar(Map<String, Integer> composicao) {
        double total = 0;
        for (Map.Entry<String, Integer> parte : composicao.entrySet()) {
            total += massaMolar(parte.getKey()) * parte.getValue();
        }
        return total;
    }
}
