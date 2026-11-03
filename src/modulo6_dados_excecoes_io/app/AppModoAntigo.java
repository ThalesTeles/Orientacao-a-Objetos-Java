import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

// Guia 18, etapa 2: o mesmo caminho com as classes de java.io, que aparecem em muito código por aí.
void main() throws IOException {
    Files.createDirectories(Path.of("dados"));
    try (BufferedWriter escritor = new BufferedWriter(new FileWriter("dados/antigo.txt"))) {
        escritor.write("linha escrita à moda antiga");
        escritor.newLine();
    }
    try (BufferedReader leitor = new BufferedReader(new FileReader("dados/antigo.txt"))) {
        System.out.println(leitor.readLine());
    }
}
