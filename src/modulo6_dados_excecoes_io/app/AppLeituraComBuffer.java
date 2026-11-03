import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

// Guia 18, etapa 4: BufferedReader e readLine() em laço até null (uma linha na memória de cada vez).
void main() throws IOException {
    Path arquivo = Path.of("dados", "leitura.txt");
    Files.createDirectories(arquivo.getParent());
    Files.writeString(arquivo, """
        CORRENTE;Márcia Ramos;1500.0
        ESPECIAL;Ana Lima;200.0;500.0

        CORRENTE;Beto Souza;0.0
        """);

    try (BufferedReader leitor = Files.newBufferedReader(arquivo)) {
        String linha;
        int numero = 0;
        while ((linha = leitor.readLine()) != null) {
            numero++;
            System.out.println(numero + ": [" + linha + "]");
        }
        System.out.println("o laço terminou com readLine() == null depois de " + numero + " linhas");
    }
}
