package modulo6_dados_excecoes_io.colecoes.banco;

import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;
import modulo5_abstracao.conta.ContaBancaria;

/**
 * Banco que guarda as contas em um Map: o número da conta é a CHAVE e a conta é o VALOR.
 * Em UML, é uma associação qualificada (Banco -> ContaBancaria, qualificada por numero).
 */
public class Banco {

    private final Map<Integer, ContaBancaria> contas = new HashMap<>();

    /** Abre a conta; devolve false se já existir uma conta com o mesmo número. */
    public boolean abrir(ContaBancaria conta) {
        return contas.putIfAbsent(conta.getNumero(), conta) == null;
    }

    /** Devolve a conta de número dado, ou null se não existir. */
    public ContaBancaria buscar(int numero) {
        return contas.get(numero);
    }

    /** Encerra a conta e a devolve (null se não existia). */
    public ContaBancaria encerrar(int numero) {
        return contas.remove(numero);
    }

    public boolean existe(int numero) {
        return contas.containsKey(numero);
    }

    public int quantidade() {
        return contas.size();
    }

    /** Visão somente de leitura, na ordem em que o HashMap guarda. */
    public Collection<ContaBancaria> listar() {
        return Collections.unmodifiableCollection(contas.values());
    }

    /** Cópia ordenada pela chave: as contas em ordem crescente de número. */
    public Collection<ContaBancaria> listarPorNumero() {
        return new TreeMap<>(contas).values();
    }
}
