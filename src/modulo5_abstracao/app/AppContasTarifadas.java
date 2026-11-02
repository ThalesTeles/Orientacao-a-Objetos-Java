import modulo5_abstracao.conta.ContaBancaria;
import modulo5_abstracao.conta.ContaCorrente;
import modulo5_abstracao.conta.ContaTarifaFixa;
import modulo5_abstracao.conta.ContaTarifaPercentual;
import modulo5_abstracao.conta.ContaTarifada;

// Guia 12, etapa 3: contrato parcial. ContaTarifada traz cobrarTarifa() pronto e exige tarifaMensal() das filhas.
void main() {
    ContaBancaria[] contas = {
        new ContaTarifaFixa("Thales Teles", 500.0f),
        new ContaTarifaPercentual("Márcia Ramos", 2000.0f),
        new ContaCorrente("Ana Lima", 300.0f)
    };

    for (ContaBancaria conta : contas) {
        if (conta instanceof ContaTarifada tarifada) {   // só as tarifadas têm cobrarTarifa()
            tarifada.cobrarTarifa();
        } else {
            System.out.println(conta.getTitular() + " não paga tarifa.");
        }
    }
}
