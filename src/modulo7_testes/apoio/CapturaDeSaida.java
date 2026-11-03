package modulo7_testes.apoio;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;

/**
 * Troca o System.out por um fluxo em memória, para que o teste possa LER o que o código imprimiu
 * (e para que a impressão não suje o relatório do JUnit). close() devolve o System.out original:
 * por isso a classe é AutoCloseable e se usa com try-with-resources (ou com @AfterEach).
 */
public class CapturaDeSaida implements AutoCloseable {

    private final PrintStream original = System.out;
    private final ByteArrayOutputStream bytes = new ByteArrayOutputStream();

    public CapturaDeSaida() {
        System.setOut(new PrintStream(bytes, true, StandardCharsets.UTF_8));
    }

    /** Tudo o que foi impresso desde a criação. */
    public String texto() {
        return bytes.toString(StandardCharsets.UTF_8);
    }

    @Override
    public void close() {
        System.setOut(original);
    }
}
