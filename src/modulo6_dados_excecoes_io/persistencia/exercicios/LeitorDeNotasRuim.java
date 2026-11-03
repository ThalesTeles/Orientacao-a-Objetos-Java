package modulo6_dados_excecoes_io.persistencia.exercicios;

import java.io.BufferedReader;
import java.io.FileReader;

/** Fixação 4 (Guia 18): soma as notas de linhas "nome;nota", com defeitos de propósito. NÃO use. */
public class LeitorDeNotasRuim {

    @SuppressWarnings("resource") // o leitor nunca é fechado: é um dos defeitos
    public double somar(String caminho) {
        double soma = 0;
        try {
            BufferedReader leitor = new BufferedReader(new FileReader(caminho));
            while (leitor.readLine() != null) {
                String linha = leitor.readLine();
                soma += Double.parseDouble(linha.split(".")[1]);
            }
        } catch (Exception e) {
        }
        return soma;
    }
}
