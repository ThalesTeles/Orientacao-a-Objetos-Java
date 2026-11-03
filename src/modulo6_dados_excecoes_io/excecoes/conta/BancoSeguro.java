package modulo6_dados_excecoes_io.excecoes.conta;

import java.util.HashMap;
import java.util.Map;

/** Banco do Guia 16 (Map<número, conta>), agora com exceções no lugar de null e de boolean. */
public class BancoSeguro {

    private final Map<Integer, ContaSegura> contas = new HashMap<>();

    public void abrir(ContaSegura conta) {
        contas.put(conta.getNumero(), conta);
    }

    /** @throws ContaInexistenteException se não houver conta com o número (no lugar de devolver null) */
    public ContaSegura buscar(int numero) throws ContaInexistenteException {
        ContaSegura conta = contas.get(numero);
        if (conta == null) {
            throw new ContaInexistenteException(numero);
        }
        return conta;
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
