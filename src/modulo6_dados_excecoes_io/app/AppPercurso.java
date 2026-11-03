import java.util.HashMap;
import java.util.Map;
import modulo5_abstracao.conta.ContaBancaria;
import modulo5_abstracao.conta.ContaCorrente;

// Guia 16, etapa 3: três formas de percorrer um Map e a contagem de palavras com merge.
void main() {
    Map<Integer, ContaBancaria> contas = new HashMap<>();
    for (String titular : new String[] {"Thales Teles", "Márcia Ramos", "Ana Lima"}) {
        ContaBancaria conta = new ContaCorrente(titular, 500.0f);
        contas.put(conta.getNumero(), conta);
    }

    System.out.println("--- keySet");
    for (Integer numero : contas.keySet()) {
        System.out.println(numero);
    }
    System.out.println("--- values");
    for (ContaBancaria conta : contas.values()) {
        System.out.println(conta.getTitular());
    }
    System.out.println("--- entrySet");
    for (Map.Entry<Integer, ContaBancaria> par : contas.entrySet()) {
        System.out.println(par.getKey() + " -> " + par.getValue().getTitular());
    }
    System.out.println("--- forEach");
    contas.forEach((numero, conta) -> System.out.println(numero + ": R$ " + conta.getSaldo()));

    System.out.println("--- contagem de palavras");
    String texto = "a vida é uma vida curta e a ciência é longa";
    Map<String, Integer> frequencia = new HashMap<>();
    for (String palavra : texto.split(" ")) {
        frequencia.put(palavra, frequencia.getOrDefault(palavra, 0) + 1);
    }
    System.out.println(frequencia);

    Map<String, Integer> comMerge = new HashMap<>();
    for (String palavra : texto.split(" ")) {
        comMerge.merge(palavra, 1, Integer::sum);
    }
    System.out.println(comMerge.equals(frequencia));
}
