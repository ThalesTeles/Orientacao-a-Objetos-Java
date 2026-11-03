import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

// Guia 18, etapa 4: ler o arquivo inteiro de uma vez (readString e readAllLines).
void main() throws IOException {
    Path arquivo = Path.of("dados", "leitura.txt");
    Files.createDirectories(arquivo.getParent());
    Files.writeString(arquivo, """
        CORRENTE;Márcia Ramos;1500.0
        ESPECIAL;Ana Lima;200.0;500.0

        CORRENTE;Beto Souza;0.0
        """);

    String tudo = Files.readString(arquivo);
    System.out.println("readString: " + tudo.length() + " caracteres");

    List<String> linhas = Files.readAllLines(arquivo);
    System.out.println("readAllLines: " + linhas.size() + " linhas");
    for (int i = 0; i < linhas.size(); i++) {
        System.out.println((i + 1) + ": [" + linhas.get(i) + "]");
    }
}
