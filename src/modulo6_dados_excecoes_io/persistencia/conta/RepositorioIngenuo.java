package modulo6_dados_excecoes_io.persistencia.conta;

import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Collection;
import modulo5_abstracao.conta.ContaBancaria;

/**
 * VERSÃO DIDÁTICA COM DEFEITO (Guia 18, Etapa 6): abre o arquivo definitivo, que é esvaziado na abertura, e escreve
 * conta por conta. Se uma conta falhar no meio, o arquivo fica pela metade e os dados antigos se perdem.
 */
public class RepositorioIngenuo {

    private final Path arquivo;

    public RepositorioIngenuo(Path arquivo) {
        this.arquivo = arquivo;
    }

    public void salvar(Collection<? extends ContaBancaria> contas) throws IOException {
        try (BufferedWriter escritor = Files.newBufferedWriter(arquivo)) {
            for (ContaBancaria conta : contas) {
                escritor.write(FormatoDeConta.paraLinha(conta));
                escritor.newLine();
            }
        }
    }
}
