import modulo5_abstracao.conta.ContaEspecial;
import modulo5_abstracao.conta.Tributavel;

// ERRO INTENCIONAL (Guia 13): ContaEspecial não assinou o contrato Tributavel.
void main() {
    Tributavel t = new ContaEspecial("Beto", 0, 100);
}
