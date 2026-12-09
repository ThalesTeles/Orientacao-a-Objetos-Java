package modulo5_abstracao.exercicios;

import java.util.Comparator;
import modulo5_abstracao.conta.ContaBancaria;

/** Guia 14 (etapa 5): uma ordem alternativa, fora da classe, com Comparator. */
public class PorTitular implements Comparator<ContaBancaria> {

    @Override
    public int compare(ContaBancaria a, ContaBancaria b) {
        return a.getTitular().compareTo(b.getTitular());
    }
}
