package modulo8_projeto.biblioteca.persistencia;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;
import modulo8_projeto.biblioteca.dominio.Biblioteca;
import modulo8_projeto.biblioteca.dominio.BibliotecaException;
import modulo8_projeto.biblioteca.dominio.Emprestimo;

/** Salva e carrega a biblioteca em três arquivos de texto dentro de uma pasta: acervo, leitores e emprestimos. */
public class RepositorioDaBiblioteca {

    private final Path pasta;

    public RepositorioDaBiblioteca(Path pasta) {
        this.pasta = pasta;
    }

    /** Primeira execução (arquivos inexistentes) é normal: devolve uma biblioteca vazia. */
    public Biblioteca carregar() throws IOException, ArquivoInvalidoException {
        Biblioteca biblioteca = new Biblioteca();
        lerLinhas("acervo.txt", linha -> biblioteca.adicionar(FormatoDeLinha.itemDeLinha(linha)));
        lerLinhas("leitores.txt", linha -> biblioteca.adicionar(FormatoDeLinha.leitorDeLinha(linha)));
        lerLinhas("emprestimos.txt", linha -> {
            var campos = FormatoDeLinha.emprestimoDeLinha(linha);
            try {
                biblioteca.restaurar(new Emprestimo(biblioteca.buscarItem(campos.codigo()),
                        biblioteca.buscarLeitor(campos.matricula()), campos.retirada(), campos.devolucao()));
            } catch (BibliotecaException e) {
                throw new IllegalArgumentException(e.getMessage(), e);
            }
        });
        return biblioteca;
    }

    public void salvar(Biblioteca biblioteca) throws IOException {
        Files.createDirectories(pasta);
        escrever("acervo.txt", biblioteca.itens(), FormatoDeLinha::paraLinha);
        escrever("leitores.txt", biblioteca.leitores(), FormatoDeLinha::paraLinha);
        escrever("emprestimos.txt", biblioteca.emprestimos(), e -> FormatoDeLinha.paraLinha(
                e.getItem().getCodigo(), e.getLeitor().getMatricula(), e.getRetirada(), e.getDevolucao()));
    }

    private void lerLinhas(String nome, Consumer<String> tratar) throws IOException, ArquivoInvalidoException {
        Path arquivo = pasta.resolve(nome);
        try (BufferedReader leitor = Files.newBufferedReader(arquivo)) {
            String linha;
            int numero = 0;
            while ((linha = leitor.readLine()) != null) {
                numero++;
                if (linha.isBlank()) {
                    continue;
                }
                try {
                    tratar.accept(linha);
                } catch (IllegalArgumentException e) {
                    throw new ArquivoInvalidoException(arquivo, numero, linha, e);
                }
            }
        } catch (NoSuchFileException e) {
            // primeira execução: nada a carregar
        }
    }

    /** Converte tudo em linhas antes de abrir o arquivo; assim, um erro de formato não deixa arquivo pela metade. */
    private <T> void escrever(String nome, Iterable<T> elementos, Function<T, String> paraLinha) throws IOException {
        List<String> linhas = new ArrayList<>();
        for (T elemento : elementos) {
            linhas.add(paraLinha.apply(elemento));
        }
        try (BufferedWriter escritor = Files.newBufferedWriter(pasta.resolve(nome))) {
            for (String linha : linhas) {
                escritor.write(linha);
                escritor.newLine();
            }
        }
    }
}
