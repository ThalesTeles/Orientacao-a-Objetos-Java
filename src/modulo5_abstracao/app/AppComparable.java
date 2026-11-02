import java.util.Arrays;
import modulo5_abstracao.conta.ContaBancaria;
import modulo5_abstracao.conta.ContaCorrente;
import modulo5_abstracao.exercicios.Produto;

// Guia 14: Comparable e compareTo.
void main() {
    ContaBancaria a = new ContaCorrente("Ana Lima", 700.0f);
    ContaBancaria b = new ContaCorrente("Thales Teles", 2000.0f);

    // O sinal do resultado é o que importa, não o valor.
    System.out.println(a.compareTo(b));   // negativo: a vem antes de b
    System.out.println(b.compareTo(a));   // positivo: b vem depois de a
    System.out.println(a.compareTo(a));   // zero: equivalentes

    // Arrays.sort exige que os elementos sejam Comparable e chama compareTo.
    Produto[] prateleira = {
        new Produto("Caderno", 18.5f),
        new Produto("Caneta", 3.2f),
        new Produto("Mochila", 120.0f)
    };
    Arrays.sort(prateleira);
    System.out.println(Arrays.toString(prateleira));

}
