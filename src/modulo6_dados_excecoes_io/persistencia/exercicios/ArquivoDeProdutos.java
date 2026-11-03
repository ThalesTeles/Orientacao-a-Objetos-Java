package modulo6_dados_excecoes_io.persistencia.exercicios;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import modulo6_dados_excecoes_io.colecoes.estoque.Produto;
import modulo6_dados_excecoes_io.persistencia.conta.ArquivoInvalidoException;

/** Resolvido 1 (Guia 18): o estoque do Guia 15 em arquivo, uma linha "codigo;nome;preco" por produto. */
public class ArquivoDeProdutos {

    private static final String SEPARADOR = ";";

    private final Path arquivo;

    public ArquivoDeProdutos(Path arquivo) {
        this.arquivo = arquivo;
    }

    /** @throws IllegalArgumentException se o nome tiver ';' ou quebra de linha (nada é gravado) */
    public void salvar(List<Produto> produtos) throws IOException {
        List<String> linhas = new ArrayList<>();
        for (Produto produto : produtos) {
            String nome = produto.getNome();
            if (nome.contains(SEPARADOR) || nome.contains("\n") || nome.contains("\r")) {
                throw new IllegalArgumentException("nome inválido para o arquivo: " + nome);
            }
            linhas.add(produto.getCodigo() + SEPARADOR + nome + SEPARADOR + produto.getPreco());
        }
        Files.write(arquivo, linhas);
    }

    public List<Produto> carregar() throws IOException, ArquivoInvalidoException {
        List<Produto> produtos = new ArrayList<>();
        try (BufferedReader leitor = Files.newBufferedReader(arquivo)) {
            String linha;
            int numero = 0;
            while ((linha = leitor.readLine()) != null) {
                numero++;
                if (linha.isBlank()) {
                    continue;
                }
                try {
                    String[] campos = linha.split(SEPARADOR, -1);
                    if (campos.length != 3) {
                        throw new IllegalArgumentException("esperados 3 campos, encontrados " + campos.length);
                    }
                    produtos.add(new Produto(Integer.parseInt(campos[0]), campos[1], Double.parseDouble(campos[2])));
                } catch (IllegalArgumentException e) {
                    throw new ArquivoInvalidoException(arquivo, numero, linha, e);
                }
            }
        } catch (NoSuchFileException e) {
            return new ArrayList<>();
        }
        return produtos;
    }
}
