package modulo7_testes.exercicios;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import modulo6_dados_excecoes_io.excecoes.conta.ContaSegura;
import modulo6_dados_excecoes_io.excecoes.conta.SaldoInsuficienteException;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;

/**
 * Resolvido 3 (Guia 19): esta suíte está VERDE e é ruim. Quatro defeitos de teste (comentados abaixo).
 * A versão corrigida está em ContaSeguraCorrigidaTest.
 */
@TestMethodOrder(MethodOrderer.MethodName.class)   // a ordem alfabética ESCONDE o defeito 4
class ContaSeguraComDefeitosTest {

    private static final List<ContaSegura> contas = new ArrayList<>();      // defeito 4: estado compartilhado

    @Test
    void depositoAumentaOSaldo() {
        ContaSegura conta = new ContaSegura("Márcia Ramos", 100.0);
        conta.depositar(50.0);
        double saldo = conta.getSaldo();                                    // defeito 1: faltou verificar
        contas.add(conta);
    }

    @Test
    void saqueAcimaDoSaldoELancaExcecao() {
        ContaSegura conta = new ContaSegura("Márcia Ramos", 100.0);
        try {
            conta.sacar(130.0);
        } catch (SaldoInsuficienteException e) {                            // defeito 2: se NÃO lançar, passa igual
            assertEquals(30.0, e.getFaltante());
        }
    }

    @Test
    void saqueDentroDoSaldoDebita() throws SaldoInsuficienteException {
        ContaSegura conta = new ContaSegura("Márcia Ramos", 100.0);
        conta.sacar(30.0);
        assertEquals(conta.getSaldo(), 70.0);                               // defeito 3: ordem trocada e sem tolerância
    }

    @Test
    void todaContaFicaGuardada() {
        assertEquals(1, contas.size());                                     // defeito 4: depende de outro teste ter rodado antes
    }
}
