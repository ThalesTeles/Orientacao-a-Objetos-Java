import modulo5_abstracao.conta.ContaCorrente;
import modulo5_abstracao.conta.Tributavel;

// Guia 13, exercício resolvido 3: o total de tributos de n contas é ALIQUOTA_PADRAO * (soma dos saldos).
float totalPeloContrato(Tributavel[] itens) {
    float total = 0;
    for (Tributavel item : itens) {
        total += item.calcularTributos();
    }
    return total;
}

void main() {
    float[] saldos = {2000.0f, 500.0f, 1250.0f};
    Tributavel[] contas = new Tributavel[saldos.length];
    float somaSaldos = 0;
    for (int i = 0; i < saldos.length; i++) {
        contas[i] = new ContaCorrente("Cliente " + (i + 1), saldos[i]);
        somaSaldos += saldos[i];
    }
    System.out.printf("Pelo contrato: %.2f%n", totalPeloContrato(contas));
    System.out.printf("Pela fórmula:  %.2f%n", Tributavel.ALIQUOTA_PADRAO * somaSaldos);
}
