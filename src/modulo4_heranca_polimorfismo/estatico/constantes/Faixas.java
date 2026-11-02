package modulo4_heranca_polimorfismo.estatico.constantes;

import java.util.List;

/** final fixa a referência, não o conteúdo do objeto (Guia 11, Etapa 4). */
public class Faixas {

    public static final int[] LIMITES_EM_MG = {10, 20, 30};

    public static final List<Integer> LIMITES_PROTEGIDOS = List.of(10, 20, 30);

    private Faixas() {
    }
}
