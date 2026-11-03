import java.nio.file.Files;
import java.nio.file.Path;

// ERRO INTENCIONAL (Guia 18): IOException é verificada.
// Não compila: unreported exception IOException; must be caught or declared to be thrown.
void main() {
    String conteudo = Files.readString(Path.of("dados", "contas.txt"));
    System.out.println(conteudo);
}
