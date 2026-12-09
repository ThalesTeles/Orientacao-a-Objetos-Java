import java.util.Arrays;
import java.util.Comparator;
import modulo5_abstracao.conta.ContaBancaria;
import modulo5_abstracao.conta.ContaCorrente;
import modulo5_abstracao.conta.ContaEspecial;
import modulo5_abstracao.conta.Tributavel;
import modulo5_abstracao.exercicios.PorTitular;

// Guia 14, etapa 5: a mesma ordem (por titular) escrita de três formas, e uma lambda para a nossa interface.
void main() {
    ContaBancaria[] contas = {
        new ContaCorrente("Thales Teles", 2000.0f),
        new ContaEspecial("Márcia Ramos", 150.0f, 1000.0f),
        new ContaCorrente("Ana Lima", 700.0f)
    };

    Arrays.sort(contas);                        // ordem natural (Comparable): por saldo
    System.out.println("saldo:    " + titulares(contas));

    // 1) uma classe com nome, que implementa Comparator
    Arrays.sort(contas, new PorTitular());
    System.out.println("classe:   " + titulares(contas));

    Arrays.sort(contas);                        // volta à ordem por saldo

    // 2) uma classe anônima: declarada e instanciada no mesmo ponto
    Arrays.sort(contas, new Comparator<ContaBancaria>() {
        @Override
        public int compare(ContaBancaria a, ContaBancaria b) {
            return a.getTitular().compareTo(b.getTitular());
        }
    });
    System.out.println("anônima:  " + titulares(contas));

    Arrays.sort(contas);                        // volta à ordem por saldo

    // 3) uma lambda: só os parâmetros e o corpo do único método abstrato
    Arrays.sort(contas, (a, b) -> a.getTitular().compareTo(b.getTitular()));
    System.out.println("lambda:   " + titulares(contas));

    // Tributavel tem um único método abstrato: também aceita uma lambda
    Tributavel taxaFixa = () -> 50.0f;
    System.out.println(taxaFixa.resumoTributos());
}

// classe de entrada: AppLambda (junto do main)
String titulares(ContaBancaria[] contas) {
    String texto = "";
    for (ContaBancaria conta : contas) {
        if (!texto.isEmpty()) {
            texto += ", ";
        }
        texto += conta.getTitular();
    }
    return texto;
}
