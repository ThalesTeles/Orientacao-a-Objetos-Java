import modulo5_abstracao.conta.ContaCorrente;
import modulo5_abstracao.conta.Tributavel;

// ERRO INTENCIONAL (Guia 13): a variável do tipo da interface só enxerga o contrato.
void main() {
    Tributavel t = new ContaCorrente("Ana", 100.0f);
    System.out.println(t.getSaldo());
}
