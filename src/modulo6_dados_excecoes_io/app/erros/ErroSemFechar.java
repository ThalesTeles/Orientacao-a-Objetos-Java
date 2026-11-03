import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

// ERRO INTENCIONAL (Guia 18): o BufferedWriter não é fechado, e o que está no buffer não chega ao arquivo.
void main() throws IOException {
    Path arquivo = Path.of("dados", "sem-fechar.txt");
    Files.createDirectories(arquivo.getParent());
    BufferedWriter escritor = Files.newBufferedWriter(arquivo);
    escritor.write("CORRENTE;Márcia Ramos;1500.0");
    escritor.newLine();
    // faltou escritor.close()
    System.out.println("tamanho do arquivo: " + Files.size(arquivo) + " bytes");
}
