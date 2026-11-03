package modulo6_dados_excecoes_io.excecoes.exercicios;

import java.util.Scanner;

/** Fixação 6 (Guia 17): leitura de inteiro validada, que repete até o usuário acertar. */
public class Entrada {

    private Entrada() {
    }

    public static int lerInteiro(Scanner teclado, int minimo, int maximo) {
        while (true) {
            System.out.print("Digite um inteiro de " + minimo + " a " + maximo + ": ");
            String linha = teclado.nextLine();
            System.out.println(linha);
            try {
                int valor = Integer.parseInt(linha.trim());
                if (valor >= minimo && valor <= maximo) {
                    return valor;
                }
                System.out.println("  fora do intervalo: " + valor);
            } catch (NumberFormatException e) {
                System.out.println("  não é um inteiro: \"" + linha + "\"");
            }
        }
    }
}
