package modulo7_testes.mini;

import static modulo7_testes.mini.MiniRunner.verificar;
import static modulo7_testes.mini.MiniRunner.verificarIgual;

import modulo6_dados_excecoes_io.excecoes.conta.ContaSegura;
import modulo6_dados_excecoes_io.excecoes.conta.SaldoInsuficienteException;

/** Testes escritos para o MiniRunner. Dois passam, um falha (de propósito) e um dá erro (de propósito). */
public class ContaDoMiniTest {

    @MeuTeste
    public void depositoSomaAoSaldo() {
        ContaSegura conta = new ContaSegura("Márcia Ramos", 100.0);
        conta.depositar(50.0);
        verificarIgual(150.0, conta.getSaldo());
    }

    @MeuTeste
    public void saqueAcimaDoSaldoLancaExcecao() {
        ContaSegura conta = new ContaSegura("Márcia Ramos", 100.0);
        try {
            conta.sacar(130.0);
            verificar(false, "deveria ter lançado SaldoInsuficienteException");
        } catch (SaldoInsuficienteException e) {
            verificarIgual(30.0, e.getFaltante());
        }
    }

    @MeuTeste
    public void expectativaErrada() {
        ContaSegura conta = new ContaSegura("Márcia Ramos", 100.0);
        verificarIgual(90.0, conta.getSaldo());
    }

    @MeuTeste
    public void erroDeProgramacao() {
        ContaSegura conta = new ContaSegura(null, 100.0);
        verificar(conta != null, "nunca chega aqui");
    }

    // Sem @MeuTeste: o executor ignora, como o JUnit ignora os métodos sem @Test.
    public void metodoAuxiliar() {
        throw new IllegalStateException("não deve rodar");
    }
}
