import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.DirectoryStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;
import modulo5_abstracao.conta.ContaBancaria;
import modulo5_abstracao.conta.ContaCorrente;
import modulo6_dados_excecoes_io.persistencia.conta.RepositorioDeContas;

// Guia 18: extras (Scanner sobre um arquivo, cópia de segurança, registro com APPEND, listar uma pasta).
void main() throws IOException {
    Path pasta = Path.of("dados", "extras");
    Files.createDirectories(pasta);

    System.out.println("--- Scanner sobre um arquivo");
    Path numeros = pasta.resolve("numeros.txt");
    Files.writeString(numeros, "10 20\n30\n");
    try (Scanner leitor = new Scanner(numeros)) {
        int soma = 0;
        while (leitor.hasNextInt()) {
            soma += leitor.nextInt();
        }
        System.out.println("soma = " + soma);
    }

    System.out.println("--- cópia de segurança antes de salvar");
    Path contas = pasta.resolve("contas.txt");
    Path copia = pasta.resolve("contas.txt.bak");
    RepositorioDeContas repositorio = new RepositorioDeContas(contas);
    repositorio.salvar(List.of(new ContaCorrente("Márcia Ramos", 1500.0f)));
    Files.copy(contas, copia, StandardCopyOption.REPLACE_EXISTING);
    repositorio.salvar(List.of(new ContaCorrente("Márcia Ramos", 1500.0f), new ContaCorrente("Ana Lima", 200.0f)));
    System.out.println("contas.txt:     " + Files.readAllLines(contas).size() + " linha(s)");
    System.out.println("contas.txt.bak: " + Files.readAllLines(copia).size() + " linha(s)");

    System.out.println("--- registro de operações com APPEND");
    Path registro = pasta.resolve("operacoes.log");
    Files.deleteIfExists(registro);
    for (String operacao : List.of("abriu 1000", "sacou 1000 300.0", "salvou 2 contas")) {
        try (BufferedWriter escritor = Files.newBufferedWriter(registro,
                StandardOpenOption.CREATE, StandardOpenOption.APPEND)) {
            escritor.write(operacao);
            escritor.newLine();
        }
    }
    System.out.print(Files.readString(registro));

    System.out.println("--- arquivos .txt da pasta (a ordem da DirectoryStream não é garantida)");
    List<String> nomes = new ArrayList<>();
    try (DirectoryStream<Path> fluxo = Files.newDirectoryStream(pasta, "*.txt")) {
        for (Path caminho : fluxo) {
            nomes.add(caminho.getFileName().toString());
        }
    }
    Collections.sort(nomes);
    System.out.println(nomes);
}
