import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;

// Guia 18, etapa 1: um arquivo de texto guarda BYTES; a codificação (charset) diz como virar caracteres.
void main() {
    String nome = "Márcia";
    System.out.println("caracteres:       " + nome.length());
    System.out.println("bytes em UTF-8:   " + nome.getBytes(StandardCharsets.UTF_8).length);
    System.out.println("bytes em ISO-8859-1: " + nome.getBytes(StandardCharsets.ISO_8859_1).length);
    System.out.println("'á' em UTF-8:     " + Arrays.toString("á".getBytes(StandardCharsets.UTF_8)));
    System.out.println("'á' em ISO-8859-1: " + Arrays.toString("á".getBytes(StandardCharsets.ISO_8859_1)));
    System.out.println("charset padrão da JVM: " + Charset.defaultCharset());

    byte[] gravados = nome.getBytes(StandardCharsets.UTF_8);
    System.out.println("lido como UTF-8:      " + new String(gravados, StandardCharsets.UTF_8));
    System.out.println("lido como ISO-8859-1: " + new String(gravados, StandardCharsets.ISO_8859_1));
}
