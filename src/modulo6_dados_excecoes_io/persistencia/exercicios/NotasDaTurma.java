package modulo6_dados_excecoes_io.persistencia.exercicios;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

/** Resolvido 3 (Guia 18): tradução de um programa em Python que lê "nome;nota" e calcula a média. */
public class NotasDaTurma {

    /** Devolve a média, ou null (o None do Python) se o arquivo não existir, tiver linha inválida ou nenhuma nota. */
    public static Double media(Path caminho) {
        List<Double> notas = new ArrayList<>();
        try (BufferedReader leitor = Files.newBufferedReader(caminho)) {
            String linha;
            int numero = 0;
            while ((linha = leitor.readLine()) != null) {
                numero++;
                linha = linha.strip();
                if (linha.isEmpty()) {
                    continue;
                }
                String[] campos = linha.split(";");
                if (campos.length != 2) {
                    throw new IllegalArgumentException("linha " + numero + ": esperados 2 campos");
                }
                notas.add(Double.parseDouble(campos[1]));
            }
        } catch (NoSuchFileException e) {
            System.out.println("arquivo não encontrado: " + caminho);
            return null;
        } catch (IllegalArgumentException e) {
            System.out.println("linha inválida: " + e.getMessage());
            return null;
        } catch (IOException e) {
            System.out.println("falha de leitura: " + e);
            return null;
        }
        if (notas.isEmpty()) {
            System.out.println("nenhuma nota no arquivo");
            return null;
        }
        double soma = 0;
        for (double nota : notas) {
            soma += nota;
        }
        return soma / notas.size();
    }
}
