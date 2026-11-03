package modulo6_dados_excecoes_io.colecoes.banco;

import java.util.ArrayList;
import java.util.List;
import modulo5_abstracao.conta.ContaBancaria;

/**
 * Versão do banco com List, só para comparar: a busca por número percorre a lista
 * e conta quantas contas precisou examinar.
 */
public class BancoEmLista {

    private final List<ContaBancaria> contas = new ArrayList<>();
    private int examinadas;

    public void abrir(ContaBancaria conta) {
        contas.add(conta);
    }

    public ContaBancaria buscar(int numero) {
        for (ContaBancaria conta : contas) {
            examinadas++;
            if (conta.getNumero() == numero) {
                return conta;
            }
        }
        return null;
    }

    public int getExaminadas() {
        return examinadas;
    }
}
