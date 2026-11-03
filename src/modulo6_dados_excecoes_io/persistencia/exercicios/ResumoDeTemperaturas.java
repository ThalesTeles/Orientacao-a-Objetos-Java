package modulo6_dados_excecoes_io.persistencia.exercicios;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/** Fixação 6 (Guia 18): resume um arquivo "dia;temperatura", ignorando comentários e linhas em branco. */
public class ResumoDeTemperaturas {

    public static String resumo(Path arquivo) throws IOException {
        double minima = Double.POSITIVE_INFINITY;
        double maxima = Double.NEGATIVE_INFINITY;
        double soma = 0;
        int validas = 0;
        List<Integer> invalidas = new ArrayList<>();
        try (BufferedReader leitor = Files.newBufferedReader(arquivo)) {
            String linha;
            int numero = 0;
            while ((linha = leitor.readLine()) != null) {
                numero++;
                if (linha.isBlank() || linha.startsWith("#")) {
                    continue;
                }
                try {
                    String[] campos = linha.split(";", -1);
                    if (campos.length != 2) {
                        throw new IllegalArgumentException("esperados 2 campos");
                    }
                    double temperatura = Double.parseDouble(campos[1]);
                    minima = Math.min(minima, temperatura);
                    maxima = Math.max(maxima, temperatura);
                    soma += temperatura;
                    validas++;
                } catch (IllegalArgumentException e) {
                    invalidas.add(numero);
                }
            }
        }
        if (validas == 0) {
            return "nenhuma leitura válida; linhas inválidas: " + invalidas;
        }
        return String.format(Locale.ROOT, "%d válidas: mín %.1f, máx %.1f, média %.2f; linhas inválidas: %s",
            validas, minima, maxima, soma / validas, invalidas);
    }
}
