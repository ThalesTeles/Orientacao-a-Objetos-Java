package modulo6_dados_excecoes_io.excecoes.conta;

import java.util.ArrayList;
import java.util.List;

/**
 * Banco que guarda as contas em uma List (Guia 15) e usa exceções no lugar de null e de boolean.
 * A busca por número percorre a lista; se nenhuma conta tiver o número, lança a exceção do domínio.
 */
public class BancoSeguro {

    private final List<ContaSegura> contas = new ArrayList<>();

    public void abrir(ContaSegura conta) {
        contas.add(conta);
    }

    /** @throws ContaInexistenteException se não houver conta com o número (no lugar de devolver null) */
    public ContaSegura buscar(int numero) throws ContaInexistenteException {
        for (ContaSegura conta : contas) {
            if (conta.getNumero() == numero) {
                return conta;
            }
        }
        throw new ContaInexistenteException(numero);
    }

    /**
     * Busca as DUAS contas antes de mexer em qualquer saldo: se alguma falhar, nada foi alterado.
     */
    public void transferir(int origem, int destino, double valor)
            throws ContaInexistenteException, SaldoInsuficienteException {
        ContaSegura de = buscar(origem);
        ContaSegura para = buscar(destino);
        de.sacar(valor);
        para.depositar(valor);
    }
}
