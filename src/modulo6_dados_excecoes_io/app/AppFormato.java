import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import modulo5_abstracao.conta.ContaBancaria;
import modulo5_abstracao.conta.ContaCorrente;
import modulo5_abstracao.conta.ContaEspecial;
import modulo6_dados_excecoes_io.persistencia.conta.FormatoDeConta;

// Guia 18, etapa 3: cada conta vira uma linha; o primeiro campo diz o tipo.
void main() throws IOException {
    List<ContaBancaria> contas = List.of(
        new ContaCorrente("Márcia Ramos", 1500.0f),
        new ContaEspecial("Ana Lima", 200.5f, 500.0f),
        new ContaCorrente("Beto Souza", 0.0f));

    Path arquivo = Path.of("dados", "formato.txt");
    Files.createDirectories(arquivo.getParent());
    try (BufferedWriter escritor = Files.newBufferedWriter(arquivo)) {
        for (ContaBancaria conta : contas) {
            escritor.write(FormatoDeConta.paraLinha(conta));
            escritor.newLine();
        }
    }
    System.out.print(Files.readString(arquivo));
}
