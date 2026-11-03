import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;

// Guia 18, etapa 4: as exceções de arquivo são IOException (verificada), em uma hierarquia própria.
String cadeia(Class<?> tipo) {
    StringBuilder texto = new StringBuilder();
    for (Class<?> atual = tipo; atual != Throwable.class; atual = atual.getSuperclass()) {
        texto.append(atual.getSimpleName()).append(" -> ");
    }
    return texto.append("Throwable").toString();
}

void main() throws IOException {
    Files.createDirectories(Path.of("dados"));

    System.out.println("--- Files.newBufferedReader de arquivo inexistente");
    try (BufferedReader leitor = Files.newBufferedReader(Path.of("dados", "nao-existe.txt"))) {
        leitor.readLine();
    } catch (NoSuchFileException e) {
        System.out.println(e);
        System.out.println(cadeia(e.getClass()));
    }

    System.out.println("--- new FileReader de arquivo inexistente (java.io)");
    try (BufferedReader leitor = new BufferedReader(new FileReader("dados/nao-existe.txt"))) {
        leitor.readLine();
    } catch (IOException e) {
        System.out.println(e);
        System.out.println(cadeia(e.getClass()));
    }

    System.out.println("--- ler uma pasta como se fosse arquivo");
    try (BufferedReader leitor = Files.newBufferedReader(Path.of("dados"))) {
        leitor.readLine();
    } catch (IOException e) {
        System.out.println(e);
        System.out.println(cadeia(e.getClass()));
    }

    System.out.println("--- bytes que não são UTF-8 válido");
    Path latino = Path.of("dados", "latino.txt");
    Files.write(latino, "Márcia".getBytes(StandardCharsets.ISO_8859_1));
    try {
        Files.readString(latino);
    } catch (IOException e) {
        System.out.println(e);
        System.out.println(cadeia(e.getClass()));
    }
}
