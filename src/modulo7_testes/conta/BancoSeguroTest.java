package modulo7_testes.conta;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;

import modulo6_dados_excecoes_io.excecoes.conta.BancoSeguro;
import modulo6_dados_excecoes_io.excecoes.conta.ContaInexistenteException;
import modulo6_dados_excecoes_io.excecoes.conta.ContaSegura;
import modulo6_dados_excecoes_io.excecoes.conta.SaldoInsuficienteException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class BancoSeguroTest {

    private BancoSeguro banco;
    private ContaSegura marcia;
    private ContaSegura ana;

    @BeforeEach
    void preparar() {
        banco = new BancoSeguro();
        marcia = new ContaSegura("Márcia Ramos", 500.0);
        ana = new ContaSegura("Ana Lima", 50.0);
        banco.abrir(marcia);
        banco.abrir(ana);
    }

    @Test
    void buscarDevolveAMesmaConta() throws ContaInexistenteException {
        assertSame(marcia, banco.buscar(marcia.getNumero()));
    }

    @Test
    void transferenciaMoveOValorSemCriarNemDestruirDinheiro() throws Exception {
        banco.transferir(marcia.getNumero(), ana.getNumero(), 120.0);

        assertAll(
            () -> assertEquals(380.0, marcia.getSaldo(), 1e-9),
            () -> assertEquals(170.0, ana.getSaldo(), 1e-9),
            () -> assertEquals(550.0, marcia.getSaldo() + ana.getSaldo(), 1e-9));
    }

    @Test
    void destinoInexistenteNaoMexeNaOrigem() {
        ContaInexistenteException e = assertThrows(ContaInexistenteException.class,
            () -> banco.transferir(marcia.getNumero(), 99999, 120.0));

        assertEquals(99999, e.getNumero());
        assertEquals(500.0, marcia.getSaldo(), 1e-9);
    }

    @Test
    void saldoInsuficienteNaoMexeEmNenhumaConta() {
        assertThrows(SaldoInsuficienteException.class,
            () -> banco.transferir(ana.getNumero(), marcia.getNumero(), 80.0));

        assertAll(
            () -> assertEquals(50.0, ana.getSaldo(), 1e-9),
            () -> assertEquals(500.0, marcia.getSaldo(), 1e-9));
    }
}
