package modulo6_dados_excecoes_io.persistencia.conta;

import modulo5_abstracao.conta.ContaBancaria;
import modulo5_abstracao.conta.ContaCorrente;
import modulo5_abstracao.conta.ContaEspecial;

/**
 * O formato de uma conta em UMA linha de texto, campos separados por ';':
 *
 *   CORRENTE;titular;saldo
 *   ESPECIAL;titular;saldo;limiteDeCredito
 *
 * O primeiro campo diz QUE TIPO de objeto reconstruir. Esta classe só conhece o formato: não abre arquivo
 * nenhum (quem lê e escreve é o RepositorioDeContas). Os erros de formato saem como IllegalArgumentException
 * (NumberFormatException é uma subclasse dela).
 */
public final class FormatoDeConta {

    public static final String SEPARADOR = ";";
    private static final String CORRENTE = "CORRENTE";
    private static final String ESPECIAL = "ESPECIAL";

    private FormatoDeConta() {
    }

    /** @throws IllegalArgumentException se o titular tiver ';' ou quebra de linha, ou se o tipo não tiver formato */
    public static String paraLinha(ContaBancaria conta) {
        String titular = conta.getTitular();
        if (titular.contains(SEPARADOR) || titular.contains("\n") || titular.contains("\r")) {
            throw new IllegalArgumentException("o titular não pode ter '" + SEPARADOR + "' nem quebra de linha: " + titular);
        }
        if (conta instanceof ContaEspecial especial) {
            return String.join(SEPARADOR, ESPECIAL, titular,
                    String.valueOf(conta.getSaldo()), String.valueOf(especial.getLimiteCredito()));
        }
        if (conta instanceof ContaCorrente) {
            return String.join(SEPARADOR, CORRENTE, titular, String.valueOf(conta.getSaldo()));
        }
        throw new IllegalArgumentException("tipo de conta sem formato definido: " + conta.getClass().getSimpleName());
    }

    /** @throws IllegalArgumentException se o tipo for desconhecido, faltarem campos ou um número for inválido */
    public static ContaBancaria deLinha(String linha) {
        String[] campos = linha.split(SEPARADOR, -1);
        String tipo = campos[0];
        if (tipo.equals(CORRENTE)) {
            exigirCampos(campos, 3);
            return new ContaCorrente(titular(campos[1]), Float.parseFloat(campos[2]));
        }
        if (tipo.equals(ESPECIAL)) {
            exigirCampos(campos, 4);
            return new ContaEspecial(titular(campos[1]), Float.parseFloat(campos[2]), Float.parseFloat(campos[3]));
        }
        throw new IllegalArgumentException("tipo de conta desconhecido: " + tipo);
    }

    private static void exigirCampos(String[] campos, int esperados) {
        if (campos.length != esperados) {
            throw new IllegalArgumentException("esperados " + esperados + " campos, encontrados " + campos.length);
        }
    }

    private static String titular(String texto) {
        if (texto.isBlank()) {
            throw new IllegalArgumentException("titular vazio");
        }
        return texto;
    }
}
