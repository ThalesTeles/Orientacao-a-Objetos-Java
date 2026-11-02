import java.util.Arrays;
import modulo5_abstracao.conta.ContaBancaria;
import modulo5_abstracao.conta.ContaCorrente;
import modulo5_abstracao.exercicios.PorTitular;

// Guia 14 (extra): ordem natural (Comparable) × ordem alternativa (Comparator).
void main() {
    ContaBancaria[] contas = {
        new ContaCorrente("Thales Teles", 2000.0f),
        new ContaCorrente("Ana Lima", 700.0f),
        new ContaCorrente("Márcia Ramos", 150.0f)
    };
    Arrays.sort(contas);                       // ordem natural: por saldo
    System.out.println(Arrays.toString(contas));
    Arrays.sort(contas, new PorTitular());     // outra ordem, sem mexer na classe
    System.out.println(Arrays.toString(contas));

    String[] nomes = {"banana", "Caju", "abacaxi"};
    Arrays.sort(nomes);                        // String já é Comparable
    System.out.println(Arrays.toString(nomes));
}
