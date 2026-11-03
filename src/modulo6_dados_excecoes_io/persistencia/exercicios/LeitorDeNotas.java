package modulo6_dados_excecoes_io.persistencia.exercicios;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

/** Fixação 4 (Guia 18): a versão corrigida de LeitorDeNotasRuim. */
public class LeitorDeNotas {

    /**
     * @throws IOException              se o arquivo não puder ser lido
     * @throws IllegalArgumentException se uma linha não tiver o formato "nome;nota" (diz qual)
     */
    public double somar(Path caminho) throws IOException {
        double soma = 0;
        try (BufferedReader leitor = Files.newBufferedReader(caminho)) {
            String linha;
            int numero = 0;
            while ((linha = leitor.readLine()) != null) {
                numero++;
                if (linha.isBlank()) {
                    continue;
                }
                String[] campos = linha.split(";");
                if (campos.length != 2) {
                    throw new IllegalArgumentException("linha " + numero + ": esperados 2 campos: " + linha);
                }
                soma += Double.parseDouble(campos[1]);
            }
        }
        return soma;
    }
}
