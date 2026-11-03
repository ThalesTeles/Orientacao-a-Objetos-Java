package modulo7_testes.erros;

import static org.junit.jupiter.api.Assertions.assertTrue;

import modulo5_abstracao.conta.ContaCorrente;
import org.junit.jupiter.api.Test;

// Fixação 6 do Guia 19: o teste ESCREVE a regra que esperamos ("tributo nunca é negativo") e a conta não a cumpre.
// Reprova de propósito: o defeito é do código (a conta aceita saldo inicial negativo), e não do teste.
class TributosDeSaldoNegativo {

    @Test
    void tributoNuncaENegativo() {
        ContaCorrente devedora = new ContaCorrente("Beto Souza", -50.0f);
        assertTrue(devedora.calcularTributos() >= 0, "tributo = " + devedora.calcularTributos());
    }
}
