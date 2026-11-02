import modulo5_abstracao.conta.Tributavel;
import modulo5_abstracao.fiscal.Imprimivel;
import modulo5_abstracao.fiscal.NotaFiscal;
import modulo5_abstracao.seguro.SeguroDeVida;

// Aula 25: uma classe pode implementar várias interfaces.
void main() {
    NotaFiscal nf = new NotaFiscal(1, 1000.0f);

    // O MESMO objeto, visto por dois contratos diferentes.
    Tributavel comoTributavel = nf;
    Imprimivel comoImprimivel = nf;

    System.out.println("Tributos: R$ " + comoTributavel.calcularTributos());
    comoImprimivel.imprimir();

    // SeguroDeVida é Tributavel, mas não é Imprimivel.
    Tributavel[] itens = {nf, new SeguroDeVida("Márcia Ramos", 100000.0f)};
    for (Tributavel item : itens) {
        if (item instanceof Imprimivel imprimivel) {   // só os que também assinaram o outro contrato
            imprimivel.imprimir();
        } else {
            System.out.println("(não imprimível) tributos R$ " + item.calcularTributos());
        }
    }
}
