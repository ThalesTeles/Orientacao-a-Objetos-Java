import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.List;

// Guia 18, etapa 2: a escrita mais curta, Files.writeString e Files.write.
void main() throws IOException {
    Path arquivo = Path.of("dados", "simples.txt");
    Files.createDirectories(arquivo.getParent());

    Files.writeString(arquivo, "primeira linha\nsegunda linha\n");
    System.out.println("--- depois do primeiro writeString");
    System.out.print(Files.readString(arquivo));

    Files.writeString(arquivo, "só esta\n");
    System.out.println("--- escrever de novo substitui o conteúdo");
    System.out.print(Files.readString(arquivo));

    Files.writeString(arquivo, "acrescentada\n", StandardOpenOption.APPEND);
    System.out.println("--- com APPEND, acrescenta no fim");
    System.out.print(Files.readString(arquivo));

    Files.write(arquivo, List.of("a", "b", "c"));
    System.out.println("--- Files.write com uma lista de linhas");
    System.out.print(Files.readString(arquivo));
}
