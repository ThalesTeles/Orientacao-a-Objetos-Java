import modulo5_abstracao.conta.ContaCorrente;
import modulo6_dados_excecoes_io.persistencia.conta.FormatoDeConta;

// ERRO INTENCIONAL (Guia 18): um titular com ';' quebraria a linha em campos a mais (IllegalArgumentException).
void main() {
    System.out.println(FormatoDeConta.paraLinha(new ContaCorrente("Souza; Beto", 10.0f)));
}
