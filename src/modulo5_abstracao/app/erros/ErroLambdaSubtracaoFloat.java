import java.util.Arrays;
import modulo5_abstracao.conta.ContaBancaria;
import modulo5_abstracao.conta.ContaCorrente;

// ERRO INTENCIONAL (Guia 14, exercício 10): compare deve devolver int, e a subtração de float dá float.
void main() {
    ContaBancaria[] contas = {new ContaCorrente("Ana", 10.5f), new ContaCorrente("Beto", 10.0f)};
    Arrays.sort(contas, (a, b) -> a.getSaldo() - b.getSaldo());
}
