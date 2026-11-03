package modulo6_dados_excecoes_io.persistencia.conta;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import modulo5_abstracao.conta.ContaBancaria;

/**
 * Guarda e recupera as contas em um arquivo de texto, uma conta por linha (formato em FormatoDeConta).
 * Tudo ou nada: ao salvar, o arquivo antigo só é trocado quando o novo foi escrito por inteiro.
 */
public class RepositorioDeContas {

    private final Path arquivo;

    public RepositorioDeContas(Path arquivo) {
        this.arquivo = arquivo;
    }

    /**
     * Reconstrói as contas do arquivo. Arquivo inexistente (primeira execução) é uma situação NORMAL: lista vazia.
     *
     * @throws ArquivoInvalidoException se alguma linha não seguir o formato (diz qual)
     * @throws IOException              se o arquivo existir e não puder ser lido
     */
    public List<ContaBancaria> carregar() throws IOException, ArquivoInvalidoException {
        List<ContaBancaria> contas = new ArrayList<>();
        try (BufferedReader leitor = Files.newBufferedReader(arquivo)) {
            String linha;
            int numero = 0;
            while ((linha = leitor.readLine()) != null) {
                numero++;
                if (linha.isBlank()) {
                    continue;
                }
                try {
                    contas.add(FormatoDeConta.deLinha(linha));
                } catch (IllegalArgumentException e) {
                    throw new ArquivoInvalidoException(arquivo, numero, linha, e);
                }
            }
        } catch (NoSuchFileException e) {
            return new ArrayList<>();
        }
        return contas;
    }

    /**
     * Grava as contas. Primeiro converte TODAS em linhas (se alguma não tiver formato, nada foi tocado); depois
     * escreve em um arquivo temporário e só então o move por cima do arquivo definitivo.
     *
     * @throws IllegalArgumentException se alguma conta não puder ser escrita no formato
     * @throws IOException              se a escrita falhar
     */
    public void salvar(Collection<? extends ContaBancaria> contas) throws IOException {
        List<String> linhas = new ArrayList<>();
        for (ContaBancaria conta : contas) {
            linhas.add(FormatoDeConta.paraLinha(conta));
        }
        Path pasta = arquivo.toAbsolutePath().getParent();
        Files.createDirectories(pasta);
        Path temporario = pasta.resolve(arquivo.getFileName() + ".tmp");
        try (BufferedWriter escritor = Files.newBufferedWriter(temporario)) {
            for (String linha : linhas) {
                escritor.write(linha);
                escritor.newLine();
            }
        } catch (IOException | RuntimeException e) {
            Files.deleteIfExists(temporario);
            throw e;
        }
        try {
            Files.move(temporario, arquivo, StandardCopyOption.ATOMIC_MOVE);
        } catch (AtomicMoveNotSupportedException e) {
            Files.move(temporario, arquivo, StandardCopyOption.REPLACE_EXISTING);
        }
    }
}
