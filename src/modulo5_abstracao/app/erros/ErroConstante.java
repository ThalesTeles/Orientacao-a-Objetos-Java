import modulo5_abstracao.conta.Tributavel;

// ERRO INTENCIONAL (Guia 13): constante de interface é final.
void main() {
    Tributavel.ALIQUOTA_PADRAO = 0.5f;
}
